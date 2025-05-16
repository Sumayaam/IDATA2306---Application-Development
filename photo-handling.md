# Photo Handling in StayFinder

This document explains how we manage hotel photos in our StayFinder project, including storage, access, resizing, and listing.

---

## 1. Photo Storage Structure

All hotel photos are **stored on the server**, inside the directory:

```
/var/www/photos/
```

Each hotel has its own subfolder named after the value in the `photo_folder` column of the `hotels` table in the database. Example folder layout:

```
/var/www/photos/
├── andante/
│   ├── exterior.jpg
│   ├── room1.jpg
│   └── lobby.jpg
├── thief/
│   ├── exterior.jpg
│   └── room-deluxe.jpg
...
```

These folders are **not created or modified by the backend**, they are managed directly on the server.

---

## 2. Serving Photos via Nginx

We use **Nginx** to serve these photos directly from the server. Here's the relevant snippet from the Nginx config:

```nginx
location /photos/ {
    alias /var/www/photos/;
}

location /resize-photos/ {
    proxy_pass http://localhost:3000/;
}
```

- `http://10.212.25.111/photos/andante/exterior.jpg` will directly serve the original file.
- `http://10.212.25.111/resize-photos/andante/exterior.jpg?w=800` will return a **resized** version of the image. Size can be adjusted as needed.

---

## 3. Image Resizing via Express.js + Sharp

We run an Express.js server on the server machine with a small resizing service powered by the [Sharp](https://sharp.pixelplumbing.com/) image library.

### Example usage:

```url
http://10.212.25.111/resize-photos/andante/lobby.jpg?w=800
```

This returns the `lobby.jpg` photo from the `andante` folder, resized to 800px wide (keeping aspect ratio).

---

## 4. Listing Available Photos via PHP

To **list all available photo files** for a hotel (without knowing names in advance), we added a PHP script on the server:

- Script path: `/var/www/html/list-photos.php`
- Accessible via:
  ```url
  http://10.212.25.111/list-photos.php?folder=<folder_name>
  ```

This script returns a JSON array of all files in the specified folder.

### Example response:

```json
["exterior.jpg", "room1.jpg", "lobby.jpg"]
```

You can then generate full image URLs using:

```js
const url = `http://10.212.25.111/resize-photos/${folder}/${photoName}?w=800`;
```

and looping through the file names in the JSON response if you want to display all photos for a hotel.

---

## 5. Original Photos on Server
To avoid storing multiple resolutions of each photo, we chose to upload only a single,
high-resolution version to the server. This meant the original images needed to be large
enough — ideally with a width of at least 2000 pixels. However, not all the photos we had
met this requirement. To address this, we used Let's Enhance (https://letsenhance.io/) to upscale the images to the
desired resolution.

In a real-world scenario, we would expect to receive high-quality images directly from
the hotels. However, for the purposes of this project, we had to work with the photos
that were available to us. All photos are from https://athotel.hopper.com/

## 6. Handling Photos
We know this probably isn't the ideal way—or the most optimal way, or even a particularly good way—to handle photos. But it's the only solution we've found that works for our current setup. We’ve had a lot of help from ChatGPT to figure out how to get this to work, especially since we didn’t have proper lectures on how to serve photos directly from a server. We were mostly left on our own to figure out how to approach this problem.

After trying different solutions, we've decided to go with this approach because it works for us right now, but we want to make it clear that we don’t believe this is the best way to handle photos in a production environment. For instance, there are some issues that could arise—like how to add more photos directly from the website itself, or how to manage photo uploads in a scalable and maintainable way.

While this method gets the job done for our project, we recognize that there are many areas that could be improved. We’re aware that this approach doesn’t offer the best long-term scalability or flexibility, and there are likely better, more efficient solutions out there.

## 7. Conclusion
In conclusion, we’ve implemented a system that allows us to display and serve images using PHP, Nginx, and Express.js, but this method is not without its limitations. It's a working solution for now, but we’ll continue to research and explore better ways to handle photo management in the future. We would definitely revisit this once we have more time or resources to develop a more robust and maintainable solution.

