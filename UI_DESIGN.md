# UI_DESIGN.md

# Productivity Focus App Design System

## 1. Design Philosophy

- Dark Cyber Dashboard
- Neumorphism + Glassmorphism
- Productivity First
- Data Visualization Driven
- Premium SaaS Quality

------

# 2. Color System

## Primary

| Token        | Value   |
| ------------ | ------- |
| Primary      | #C8FF2E |
| PrimaryDark  | #B6FF00 |
| PrimaryLight | #D4FF4D |

## Secondary

| Token       | Value   |
| ----------- | ------- |
| Purple      | #A855F7 |
| PurpleDark  | #9333EA |
| PurpleLight | #C084FC |

## Accent

| Token  | Value   |
| ------ | ------- |
| Orange | #FF8A3D |
| Danger | #FF6B35 |

## Surface

| Token          | Value   |
| -------------- | ------- |
| Background     | #12151C |
| Surface        | #1A1D26 |
| SurfaceVariant | #202330 |
| Card           | #25283A |

## Typography Colors

| Token         | Value   |
| ------------- | ------- |
| TextPrimary   | #FFFFFF |
| TextSecondary | #A1A6B3 |
| TextTertiary  | #7A7F91 |

------

# 3. Typography

## Font Family

Primary:

- HarmonyOS Sans
- MiSans
- Inter

## Type Scale

| Style   | Size |
| ------- | ---- |
| Display | 32   |
| H1      | 28   |
| H2      | 24   |
| H3      | 20   |
| Body    | 16   |
| Caption | 12   |

------

# 4. Spacing System

4
8
12
16
24
32
40
48
64

------

# 5. Radius System

XS = 8
SM = 12
MD = 16
LG = 24
XL = 32
FULL = 999

------

# 6. Component Specification

## Dashboard Card

- Height: 220dp
- Radius: 24dp
- Dark Gradient
- Neon Highlight

## Progress Ring

- Stroke: 12dp
- Glow Effect
- Animated Progress

## FAB

56dp × 56dp

Primary Color

## Bottom Navigation

4 Tabs

- Home
- Analytics
- Focus
- Profile

------

# 7. Material 3 Theme

```kotlin
val md_theme_light_primary = Color(0xFFC8FF2E)
val md_theme_dark_primary = Color(0xFFC8FF2E)

val md_theme_dark_background = Color(0xFF12151C)
val md_theme_dark_surface = Color(0xFF1A1D26)

val md_theme_dark_secondary = Color(0xFFA855F7)
val md_theme_dark_tertiary = Color(0xFFFF8A3D)
```

------

# 8. Figma Design Tokens

```json
{
  "color": {
    "primary": "#C8FF2E",
    "secondary": "#A855F7",
    "accent": "#FF8A3D",
    "background": "#12151C",
    "surface": "#1A1D26"
  },
  "radius": {
    "sm": 12,
    "md": 16,
    "lg": 24
  }
}
```

------

# 9. Jetpack Compose Theme.kt

```kotlin
private val DarkColors = darkColorScheme(
    primary = Color(0xFFC8FF2E),
    secondary = Color(0xFFA855F7),
    tertiary = Color(0xFFFF8A3D),
    background = Color(0xFF12151C),
    surface = Color(0xFF1A1D26)
)
```

------

# 10. Flutter ThemeData

```dart
ThemeData darkTheme = ThemeData(
  brightness: Brightness.dark,
  primaryColor: Color(0xFFC8FF2E),
  scaffoldBackgroundColor: Color(0xFF12151C),
  cardColor: Color(0xFF1A1D26),
);
```

------

# 11. Tailwind Tokens

```css
:root{
 --primary:#C8FF2E;
 --secondary:#A855F7;
 --accent:#FF8A3D;

 --background:#12151C;
 --surface:#1A1D26;

 --text:#FFFFFF;
 --text-secondary:#A1A6B3;
}
```

------

# 12. Home Screen High-Fidelity Specification

## Header

- Avatar
- Greeting
- Weather
- Date

## Hero Card

72% Progress Ring

Statistics:

- Tasks
- Focus Time
- Completion Rate

## Current Projects

Cards:

- Work
- Learning
- Life

## Analytics Module

- Focus Trend Chart
- Weekly Statistics
- AI Insights

## Floating Action Button

Center Right

Action:

- Create Task

## Bottom Navigation

Home
Analytics
Focus
Profile

------

# 13. AI Coding Prompt

Create a modern Android productivity app using Material 3.

Requirements:

- Dark theme
- Neon green primary color
- Neumorphism cards
- Glassmorphism overlays
- Animated progress ring
- Analytics dashboard
- Bottom navigation
- Jetpack Compose
- Responsive layout
- Premium SaaS quality