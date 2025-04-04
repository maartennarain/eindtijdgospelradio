# Eind Tijd Gospel Radio Website

This is a simple website for Eind Tijd Gospel Radio with an embedded audio player.

## Files Structure
- `index.html` - Main website layout
- `css/style.css` - Stylesheet for the website
- `js/` - JavaScript files for functionality:
  - jquery.min.js - jQuery library
  - modernizr.custom.53451.js - Modernizr for browser feature detection
  - jquery.gallery.js - Gallery functionality
- `img/` - Image files:
  - Logo02.png - Main logo image
  - Jn14.png - Scripture image
  - info.png - Information image
- `fonts/` - Local font files:
  - julius-sans-one.css - CSS for local font
  - julius-sans-one.woff - WOFF format font file
  - julius-sans-one.woff2 - WOFF2 format font file

## Performance Optimizations
The website has been optimized for performance:
- Local font loading instead of remote Google Fonts
- Deferred loading of non-critical JavaScript
- Preloading of critical CSS and JavaScript
- Properly sized images with lazy loading
- Local resources used for Open Graph tags

## Stream URL
The website uses the following audio stream:
- https://eu8.fastcast4u.com/proxy/eindtijd?mp=/1
