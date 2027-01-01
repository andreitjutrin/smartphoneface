# Watch face: Galaxy Watch 8 Classic

Reference: `design/face.png` and `design/face.svg` (480x480). Icons: `design/icon-*.svg`. Values shown are sample data.

## Build rules
- Wear OS watch face in **Watch Face Format** (XML only, no code, no services, no polling).
- 480x480 round canvas. Confirm the device resolution with `adb shell wm size`.
- Black `#000000` background. No seconds, no animations.
- Keep the bottom 20% (y > 385) empty for the Now Bar timer.

## Layout (top to bottom, centre x = 240 unless stated)
| Element | Position (x, baseline y) | Size | Colour |
|---|---|---|---|
| Battery arc, track | ends (90,83) and (390,83), radius 234, width 22, round caps | - | `#2C2C2C` |
| Battery arc, fill | same path, left to right by battery % | - | see below |
| Battery % | 240, 73 | 27 | `#FFFFFF` |
| Date `FRI · 1 JAN` | 240, 129, letter spacing 6 | 35 medium | `#D1D1D1` |
| Time, 12-hour `12:30` | 221, 253 | 133 medium | `#FFFFFF` |
| AM/PM | 426, 251 | 25 | `#B3B3B3` |
| Divider | x 66 to 414, y 289, width 3 | - | `#854F0B` |
| Steps today `4,218` | 153, 363 | 57 | `#D1D1D1` |
| Temperature `7°` (Celsius) | 308, 363 | 57 | `#FFB000` |
| Weather icon | box about x 344-398, y 316-365 | ~52 | see below |

No labels. The only icons are the weather icons.

## Battery arc colour
- Above 30%: amber `#FFB000`
- 11-30%: deep orange `#FF5F1F`
- 10% and below: red `#E53935`

## Weather
One icon for the current condition, using built-in Watch Face Format weather data only.

| Condition | Icon | Colour |
|---|---|---|
| Clear, day | sunny | `#B3B3B3` |
| Clear, night | clear-night | `#B3B3B3` |
| Partly cloudy (use for day and night) | partly-cloudy | `#B3B3B3` |
| Cloudy, overcast | cloudy | `#B3B3B3` |
| Fog, mist | fog | `#B3B3B3` |
| Rain, drizzle, showers, sleet | rain | `#FFB000` |
| Snow | snow | `#FFB000` |
| Thunderstorm | thunderstorm | `#FFB000` |

- `partly-cloudy` shows a sun; at night use `cloudy` instead.
- If weather is unavailable, hide temperature and icon and centre the steps.
- Map every condition value the format defines; check the official reference for names.

## Always-on (ambient) mode
Time, AM/PM and date only, dimmed. Everything else hidden.

## Check before building
- Verify data source names and the minimum Watch Face Format version for weather against the official docs.
- Convert SVG icons to a supported format (PNG) or draw them with format shapes.

## Done when
1. XML validates and the build succeeds.
2. Installed over adb (ask for IP, ports and pairing code).
3. Screenshot matches `design/face.svg`.
4. With a timer running, the Now Bar does not cover the steps row.
