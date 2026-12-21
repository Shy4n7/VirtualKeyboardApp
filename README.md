# Virtual Keyboard

**Type in the air: a webcam keyboard you control by pointing your index finger, built with MediaPipe and OpenCV.**

![Typing the word TYPEWRITER by pointing at keys](docs/demo.gif)

*Recorded by running the app on frames built from a public MediaPipe sample hand photo, not a live webcam.*

## Features

- QWERTY keyboard drawn over the camera view, with Space, Back and Clear
- Point at a key with your index finger to type it
- Closing your hand into a fist stops typing
- Typed text appears in a second window
- Runs locally on the CPU

## Tech stack

Python, MediaPipe Hands, OpenCV, NumPy

## How to run

You need Python 3.9 to 3.12 and a webcam. The pinned MediaPipe version has no build for Python 3.13 or newer.

```bash
git clone https://github.com/Shy4n7/VirtualKeyboardApp.git
cd VirtualKeyboardApp
pip install -r requirements.txt
python src/virtual_keyboard.py
```

Press `Esc` to quit.

## How it works

1. MediaPipe finds 21 hand landmarks in each mirrored frame.
2. The index finger counts as extended when its tip (landmark 8) is above its middle joint (landmark 6).
3. If the fingertip is inside a key, that key is typed.
4. A 0.3 second delay between key presses stops one touch from typing dozens of letters.

## Limitations

- Holding your finger on a key repeats it every 0.3 seconds. There is no click gesture.
- Text stays in the app window. It is not sent to other programs.
- The keyboard sits at the bottom of the frame, so your palm can leave the picture on the lower rows and tracking drops out. Sitting further from the camera helps.

## Results

No accuracy or typing speed test has been run for this project.

## What I learned

- Simple landmark comparisons are enough for basic gestures, with no extra model to train.
- Without a delay, a detector that runs on every frame types the same key again and again.
- Where the controls sit on screen matters as much as the model, because tracking fails once the palm is out of view.

## License

[MIT](LICENSE)
