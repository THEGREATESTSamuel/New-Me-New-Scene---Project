# Project: New Scene, New Me

## Introduction

Software engineers develop programs to create visual and audio experiences using object-oriented programming. As we begin 2026, your goal is to create an animation program that reflects on your experiences from 2025 and visualizes your goals and aspirations for the year ahead using the Theater and Scene API.

## Requirements

Use your knowledge of object-oriented programming, one-dimensional (1D) arrays, algorithms, and the Theater/Scene API to create your animation program:
- **Write Scene subclasses** – Create two Scene subclasses: one to visualize your 2025 recap (LastYear) and another to project your 2026 goals (ThisYear). Each class must include both a no-argument constructor and a parameterized constructor.
- **Use private instance variables** – Implement proper encapsulation by declaring instance variables as private in your Scene subclasses.
- **Create 1D arrays** – Create at least two 1D arrays to store data for your scenes. One array must be created using an initializer list, and one array must be populated by reading from a text file using the FileReader class.
- **Write a method** – Write a method that finds or manipulates the elements in a 1D array to provide the information your user needs.
- **Access and modify array elements** – Use algorithms to traverse, access, and/or modify elements in your 1D arrays to display personalized content in your scenes.
- **Use logic and iteration** – Incorporate selection statements (if/if-else) and loops (while, for, or enhanced for) to control the flow and display of content in your scenes.
Incorporate variety of media – Use at least four different types of Scene API methods across both scenes (examples: drawImage(), drawText(), drawRectangle(), drawEllipse(), playSound(), setTextStyle(), setFillColor(), etc.).
- **Create a UML diagram** – Design a UML class diagram showing your Scene subclasses with their instance variables, constructors, and methods before you begin coding.
- **Document your code** – Use multi-line comments to explain the purpose of each method (including preconditions and postconditions) and single-line comments to explain code segments.

## UML Diagram 

Put an image of your UML Diagram here. Upload the image of your UML Diagram to your repository, then use the Markdown syntax to insert your image here. Make sure your image file name is one work, otherwise it might not properly get displayed on this README. 

![UML Diagram for my project](umlDiagram.jpeg) 

## Description of 2025 recap

2025 is a year which I will forever look back on with joyous eyes. As displayed by my pictures, I had many wonderful experiences and hope to carry this into the new year. My first picture was of my brother, of whom had received his first ever lineup when he went to have a haircut. It looked a little odd at first, as I had never seen anything of such sort on him, and immedietely decided to take a picture. My mother has barred both my brother and me from EVER receiving a lineup again. The second image is of my dog, Maya. She is a goldendoodle as was 5 years old at the time the picture was taken. There is no moment she cannot be the star of, and she seems to always cheer me up. The third picture is of a family roadtrip to San Francisco. The image was taken at Fisherman's Wharf, and the trip consisted of travel to San Francisco, Monterey, and then down the Pacific Coastline back to Los Angeles. The last picture is an image of the Chatsworth Basketball State Finalist Team, taken after our winning of the DII Regional Championship and the defeat of Bakersfield Christian. After this, we travelled to Sacramento for the State Championship. We were sadly defeated by Jesuit, but this was an experience I will never forget.

## Description of 2026 goals
Sacramento
This year, I seek to grow both physically and mentally. My first goal is to return to Sacramento for another shot at the State Title. Being so close to grasping the title left me hungry, and I wish to quench it by a return to the state championship. My second goal is to receive a 5 on a majority of my AP tests. I am currently taking 4 AP's, and I seek to get a 5 on each classes' respective test, a true testament to perseverance and hardwork. My third goal is to read a book a month. I highly enjoying reading, from philosophical books to entertaining novels. It is also very healthy for one's mind, and I want to read more as an alternative to electronics. My fourth goal is to be less judgemental of others. I have realized that often times people make fun of others to verify that they themselves are enough. This is simply a matter of convenience, for everyone can be talented in a variety of different things. I have realized that everyone is simply doing their best, and there is no comedy in that.
## Scene API Usage

Describe how you were able to use the various methods from the Scene API to create your animation. 
I utilized a plethora of methods from the Scene API to create my animation. I consistently used drawImage() to display my image on screen, and used getWidth when drawing my images to ensure no pictures were distorted. I used methods such as createCaptionBox() and drawBanner(), provided by my teacher Mr.Aiello, with drawText() being an intrinsic part of these methods. pause() was essential to my project, as it allowed the viewer to have enough time to read my text and view my image. I also utilized clear() to make sure no text pieces or images overlapped in a way that hindered the viewability of the project.