import sys
import os
import cv2
import mediapipe as mp
import numpy as np

# Fix for PyInstaller to find mediapipe models
if getattr(sys, 'frozen', False):
    base_path = sys._MEIPASS
else:
    base_path = os.path.dirname(__file__)

os.environ["MEDIAPIPE_MODULES_PATH"] = os.path.join(base_path, "modules")

# Mediapipe Hands
mp_hands = mp.solutions.hands
mp_drawing = mp.solutions.drawing_utils
hands = mp_hands.Hands(max_num_hands=1, min_detection_confidence=0.7)

# OpenCV setup
cap = cv2.VideoCapture(0)
cap.set(3, 640)
cap.set(4, 480)

# Typing box
typing_text = ""

# Define keyboard layout
keys = [
    ["Q","W","E","R","T","Y","U","I","O","P"],
    ["A","S","D","F","G","H","J","K","L"],
    ["Z","X","C","V","B","N","M","CLEAR"]
]

# Draw keyboard
def draw_keyboard(img):
    h, w, _ = img.shape
    key_w = w // 10
    key_h = 50
    for i, row in enumerate(keys):
        for j, key in enumerate(row):
            x = j * key_w
            y = 480 - (len(keys) - i) * key_h
            cv2.rectangle(img, (x, y), (x+key_w, y+key_h), (200,200,200), -1)
            cv2.putText(img, key, (x+15, y+35), cv2.FONT_HERSHEY_SIMPLEX, 1, (0,0,0), 2)
    return img

# Detect hand gesture
def get_finger_state(hand_landmarks):
    if not hand_landmarks:
        return None
    tips_ids = [4, 8, 12, 16, 20]
    fingers = []
    # Thumb
    fingers.append(hand_landmarks.landmark[tips_ids[0]].x < hand_landmarks.landmark[tips_ids[0]-1].x)
    # Other fingers
    for id in range(1,5):
        fingers.append(hand_landmarks.landmark[tips_ids[id]].y < hand_landmarks.landmark[tips_ids[id]-2].y)
    return fingers

while True:
    ret, frame = cap.read()
    if not ret:
        break

    frame = cv2.flip(frame, 1)
    img_rgb = cv2.cvtColor(frame, cv2.COLOR_BGR2RGB)
    result = hands.process(img_rgb)
    
    h, w, _ = frame.shape
    key_w = w // 10
    key_h = 50

    if result.multi_hand_landmarks:
        hand_landmarks = result.multi_hand_landmarks[0]
        mp_drawing.draw_landmarks(frame, hand_landmarks, mp_hands.HAND_CONNECTIONS)
        fingers = get_finger_state(hand_landmarks)
        if fingers:
            # Index finger tip
            ix = int(hand_landmarks.landmark[8].x * w)
            iy = int(hand_landmarks.landmark[8].y * h)

            # Detect which key is hovered
            row_height = 50
            for i, row in enumerate(keys):
                y_start = 480 - (len(keys) - i) * row_height
                y_end = y_start + row_height
                for j, key in enumerate(row):
                    x_start = j * key_w
                    x_end = x_start + key_w
                    if x_start < ix < x_end and y_start < iy < y_end:
                        cv2.rectangle(frame, (x_start, y_start), (x_end, y_end), (0,255,0), 3)
                        if fingers[1] and not any(fingers[2:]):  # only index finger up
                            if key == "CLEAR":
                                typing_text = ""
                            else:
                                typing_text += key

    # Draw typing area
    cv2.rectangle(frame, (650, 50), (1000, 150), (255,255,255), -1)
    cv2.putText(frame, typing_text, (660, 120), cv2.FONT_HERSHEY_SIMPLEX, 2, (0,0,0), 3)

    # Draw keyboard
    frame = draw_keyboard(frame)

    cv2.imshow("Virtual Keyboard", frame)
    if cv2.waitKey(1) & 0xFF == 27:
        break

cap.release()
cv2.destroyAllWindows()
