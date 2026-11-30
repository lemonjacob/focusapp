BlockAPP: Block distracting websites while studying to help you focus


## Problem:
I keep procrastinating when trying to study. Sometimes opening youtube, twitter, or a video game when attempting to get my homework done. 

## Solution:
Create a java swing gui that edits my computer's hosts file when I indicate studding to block resolution of social media and steam when I indicate I am studying. I will have to put a listed goal in the program before studding that I have to complete before the unlock. It will also keep track of study hours and allow some breaks.

![Diagram of App](./map.png)
|  | Urgent | Not Urgent |
| :---- | :---- | :---- |
| **Important** | **Do \- (Your MVP)**  Take in info about what your working on  Allow toggle of on vs off on hosts file Allow customizbility of blocked things | **Schedule \- (For V2.0+)**  Saving sessions in history   Allow looking into stats of how long you have studied  Breaks with multiple running tasks |
| **Not Important** | **Delegate \- (Use a library)**  File writing  Check processes Creating a ui | **Delete \- (Cut it)**  Doing deep analysis of traffic  Make ui look fancy Password system |

## Planned Tech Stack:
Use java swing for ui and Files class for reading and writing data
Hosts file path for windows is "C:\Windows\System32\drivers\etc\hosts"
Hosts file path for Mac/Linux /etc/hosts
Using Latest version of gradle

## How it works

The program edits your computers hosts file to redirect vists to "blocked" webistes to localhost. This prevents you from visting them. It them removes these lines afterward.

## How to run:
1. Install Java of 25+
2. Run git clone https://github.com/lemonjacob/focusapp
3. cd into the cloned directory
4. Run sudo ./gradlew run (make sure sudo in enabled if using Windows)
5. Add a file in the same directory called Block.txt containing one domain per line to be added to hosts file.

## Roadmap:

- \[ x ] Works on Windows  
- \[ x ] Works on Mac  
- \[ x ] Works on Linux
- \[ x ] Customizable block list
- \[ x ] Clock to see how long you have worked

## Walkthrough vid

https://youtu.be/Vy8NPTN15L4


