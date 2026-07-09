/**
 * jquery.gallery.js
 * A simple gallery plugin for jQuery
 * 
 * This is a simplified version of a gallery script that would typically handle
 * the slideshow functionality mentioned in the HTML file
 */
;(function(jQuery) {

    jQuery.fn.gallery = function(options) {
        
        // Default options
        var defaults = {
            autoplay: false,
            interval: 3000, // ms
            speed: 800,     // animation speed
            easing: 'ease-in-out'
        };
        
        var settings = jQuery.extend({}, defaults, options);
        
        return this.each(function() {
            
            var $container = jQuery(this),
                $slides = $container.find('.dg-wrapper > a'),
                slidesCount = $slides.length,
                current = 0,
                isAnimating = false,
                slideTimer;
            
            // Initialize
            function init() {
                // Set up the slides
                $slides.each(function(i) {
                    var $slide = jQuery(this);
                    
                    // Position slides in a circle
                    var angle = i * (360 / slidesCount),
                        transform = 'translateX(-50%) translateY(-50%) rotateY(' + angle + 'deg) translateZ(300px)';
                    
                    $slide.css({
                        'transform': transform,
                        '-webkit-transform': transform
                    });
                    
                    if (i === 0) {
                        $slide.addClass('dg-current');
                    }
                });
                
                // Navigation
                $container.find('.dg-prev').on('click', function() {
                    navigate('prev');
                    return false;
                });
                
                $container.find('.dg-next').on('click', function() {
                    navigate('next');
                    return false;
                });
                
                // Start autoplay if enabled
                if (settings.autoplay) {
                    startSlideshow();
                }
            }
            
            // Navigate to prev/next slide
            function navigate(direction) {
                if (isAnimating) return false;
                isAnimating = true;
                
                var oldCurrent = current;
                
                if (direction === 'next') {
                    current = (current + 1) % slidesCount;
                } else {
                    current = (current - 1 + slidesCount) % slidesCount;
                }
                
                // Update classes
                $slides.removeClass('dg-current');
                $slides.eq(current).addClass('dg-current');
                
                // Animate rotation
                var containerTransform = 'rotateY(' + (-current * (360 / slidesCount)) + 'deg)';
                $container.find('.dg-wrapper').css({
                    'transform': containerTransform,
                    '-webkit-transform': containerTransform
                });
                
                // Animation complete
                setTimeout(function() {
                    isAnimating = false;
                }, settings.speed);
            }
            
            // Start the slideshow
            function startSlideshow() {
                slideTimer = setInterval(function() {
                    navigate('next');
                }, settings.interval);
            }
            
            // Stop the slideshow
            function stopSlideshow() {
                if (slideTimer) {
                    clearInterval(slideTimer);
                }
            }
            
            // Initialize the gallery
            init();
            
            // Expose methods
            return {
                next: function() {
                    navigate('next');
                },
                prev: function() {
                    navigate('prev');
                },
                start: startSlideshow,
                stop: stopSlideshow
            };
        });
    };
    
})(jQuery);
