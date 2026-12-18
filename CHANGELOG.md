# Changelog

## [Unreleased]
### Added
- A "Use system colors" setting (Settings > Appearance, Android 12 and newer), off by default.
- On Motorola phones only, a "Motorola: monitor stops?" row in Settings > Notifications and reminders explains that the Device Care app has been reported to close apps every hour on the hour, and how to disable it. The row is not shown on other phones.
- A short log of the monitor service (starts, restarts by Android, stops, errors) and the reasons Android recorded for earlier stops of the app, saved only on the device and listed in the export (`serviceStarts`, `processExits`), to find out why the monitor stops in the background.

### Changed
- Small panels in Settings (update alerts, the Motorola tip) now open and close on the page itself, with the current choice marked, instead of a dialog in the middle of the screen.
- The monitor now shows its notification as soon as it starts, before loading the saved history, so it no longer appears late when you open the app (or fails to appear in time on a slow start). If Android refuses to start it in the foreground, or one sample fails, it no longer takes the whole app down: it stops quietly or tries again in 5 seconds.
- The app now has its own color palette, taken from the launcher icon (cyan on near-black surfaces with dark teal containers, no deep blue), in the light, dark and AMOLED themes. The gauges keep their own status colors. Before, it always followed the wallpaper colors; that is now the "Use system colors" option. The home screen widget always uses the app's colors.

## [0.2.0] - 2026-11-13
### Added
- A "Language" row in Settings > Appearance that opens the system language screen for the app (the system list of languages on Android 12 and older). The app still has no language picker of its own.
- The level history now also keeps the current, voltage and temperature of each sample (older samples have none).
- Export data (Settings): saves one JSON file with the device details (manufacturer, model, build, Android and security patch), the battery now, estimated and device capacity with every detection source, the 14-day level history, every charging session with its curve, consumption rates and the time each app was used, with the app names and package names (the whole period, each day and each hour of the last day, with the estimated drain share). Days and hours before the level history started still list the usage times Android has; the drained percentage, mAh, screen-on and screen-off time and the estimated shares cover the part with history and say so. The file goes to the place chosen in Android's file picker and is not sent anywhere.

### Changed
- The build for inspection is now named `joule-arc_vX.Y.Z-build<n>.apk`, and the Actions artifact carries the same name. The public release keeps `joule-arc_vX.Y.Z.apk`.
- Charging sessions: if the charger is unplugged and plugged back within 5 minutes, the session carries on instead of starting a new one. The session page lists each pause (time and length), and the charging time, average current and rate leave the pauses out. Unplugging at 100% ends the session at once, with no waiting. Sessions already saved are not changed. The history shows a session waiting for the charger as "Paused" until it resumes or closes. The export lists `pauses`, `chargingMs` and `paused` for each session.
- Battery health is now measured against the capacity the system reports (the same reference AccuBattery uses), always. The device capacity field in Settings was removed. The capacity card, the device sheet and the health details show the system value and the manufacturer's advertised one, each with its name.
- The app logs the capacity the system reports over time, and the export lists it (`systemAdjustedLog`, `systemMah`, `manufacturerMah`), to show whether it is fixed or follows the battery's wear.
- Settings are now grouped by category with a heading each: Appearance, Battery, Notifications and reminders, Data, Updates and About.
- Large numbers now use the thousands separator of the language (1.570 mA in Portuguese, 1,570 mA in English) everywhere: current, capacity, consumption, history, notification, tile and widget.
- The "Show system apps" menu has rounded corners and sits slightly away from the three-dot button. The snooze menu of the update screen got the same shape.
- The active and background colors in an app's usage breakdown are now fixed (blue and amber) instead of following the system color, so they are easy to tell apart.
- Privacy policy: the list of links that open in the browser now matches the app (developer profile, changelog and license were missing).

### Fixed
- The highest/lowest current records and the min/max readings no longer take the spike of the reading taken at the instant a charger is plugged in or out (a loose cable once recorded a false 7.4 A drain record). A record already polluted stays until you reset the records in Settings.
- The export no longer lists as a gap a short silence in which the battery level did not change while the phone slept (the monitor was running; it just had nothing to record).
- Settings and History keep their scroll position when you open About or a session and come back.
- Long one-word values in the reading tiles ("Discharging") no longer break in the middle of the word; the text shrinks to fit.
- The health details and the device sheet still told the user to set the device capacity in Settings, a field that no longer exists. The texts now describe the system-reported reference. The manufacturer capacity is labeled "theoretical" instead of "assumed".
- Notification, widget and tile were slow with the screen on and another app in front (every 30 s and 60 s). They now refresh every second and every 2 seconds while the screen is on.
- Export: hours or days without level samples now say `noLevelData` with a null drain instead of 0, and a drop across a gap is no longer lumped into one hour. The export also lists the gaps in the level history and whether the app is exempt from battery restrictions.
- Some phones (reported in microamps) showed a standby current such as 15 mA as 15 000 mA, which inflated the recorded highest current and could skew the averages and the time-left estimate. The app now learns the unit of the current reading per device. The recorded highest and lowest currents were reset once because of that.
- A phone that was still charging (for example at 90%, with 1 A going in) could be shown as "Losing charge" with the amber warning. The learned current direction now uses votes (a discharge on battery and a steady charge both count) instead of the last single reading, and once it is known the current decides, even when the system status says discharging.

## [0.1.0] - 2026-11-09
First public version.

### Added
- Persistent foreground-service notification that keeps monitoring the charging system, restarted after reboot. Its title is the state ("Charging", "Discharging"...), with current, level and temperature below. Sampling: every 500 ms with the app open, every 2 s while charging with the screen off, every 30 s otherwise, and at once on any battery event.
- Single home screen with the main readings, and separate pages for charging history, consumption, usage by app and settings.
- Current gauge centered on zero (negative = out of the battery, positive = into it), with % per hour, time to full or time left, and the highest and lowest current recorded (with reset). The gauge keeps its scale: it grows at once when needed and shrinks only after the value stays low for a while.
- Amber state and warning when a charger is connected but the battery is not charging or is losing charge (weak or faulty charger or cable, charging limit or protection). It waits 45 seconds after the reading turns odd ("Checking charge"), and the current direction is learned per device from the sign it reports.
- Readings grid with small gauges and plain-language ratings (Normal, Warm, Good, Fast, Heavy use...): voltage, temperature, level, power, status, power source, health, technology and cycle count. Tap any reading for a detail sheet with a colored range, lowest and highest since the app was opened, what the charger offers (when the system reports it) and what the value means. The texts fit the situation: with no charger connected they no longer tell you to unplug or keep charging. Charging power from 65 W up is shown in blue (above the ideal range, not harmful).
- Battery capacity card: charge now, full charge today (estimated from the charge counter, sampled only when the level changes and smoothed), capacity lost to wear and device capacity, with estimated health.
- Device capacity detected by the app from the rated "battery.capacity" of the system power profile (the adjusted value some phones report is ignored), then from the framework's XML resource and the kernel node when readable; the value typed in Settings always wins. The Device row says where the detected value came from.
- Device section: one panel that opens a single sheet with model, manufacturer, Android version, API level, security update, device code and device capacity.
- Charging session history (stored only on the device), a comparison of the fastest and slowest power source and time of day, and a page for each session with its current and level curves.
- Consumption page: battery drain with the screen on and off (percent and estimated mAh per hour), estimated battery life at those rates, and the times of day that drain the most and the least.
- Usage by app page, inspired by Android's own: hourly battery level for 24 hours, daily usage for 14 days, last charge to 100% and a per-app list with icons and an estimated percentage (Android does not let regular apps read per-app mAh).
  - Tap a bar to see only that hour (24 hours) or that day (14 days, which also shows the hours of the chosen day); tap it again to go back to the overall view. Holding a bar shows its time.
  - System apps are hidden by default; the three-dot menu shows them. Percentages still count them, so the shown apps may add up to less than the total.
  - Tapping an app opens its page: total time, active and background time and the estimated share of the battery of each, drawn as a bar filled by battery percentage.
  - The list keeps its scroll position when you open an app and come back.
- Settings switch for the persistent notification, on by default. Turned off, the notification disappears from the shade and the monitor runs only while the app is open: history, reminders, the tile and the widget stop updating in the background (the reminders already sent stay). Turning it on again brings it back at once.
- Charge reminder (unplug at a chosen level) and low battery reminder, off by default.
- Settings: theme (system, light, dark, AMOLED), °C or °F, reminders, app protection (battery restrictions), device capacity, dual-cell battery, predictive back, update alerts and a manual check, reset recorded values, report a problem by email, source code, and About (developer, project, legal pages, license).
- New version notice: the app asks GitHub for the latest release (kept with its ETag), compares it number by number with the installed version and, if newer, shows a full-screen notice with the release notes. "Not now" lasts until the app is opened again; the bell snoozes for a week or a month or skips that version. Updates are never installed by the app: "Download" opens the browser. The developer's GitHub picture is shown in About, saved on the device and refreshed at most once a week. The app declares the internet permission only for these two requests.
- Quick Settings tile and home screen widget with the live current, status, level and power.
- Predictive back: the current page slides with your finger over the page below, always to the right; the on-screen back button plays the same slide-out. On by default, with a switch in Settings.
- Material 3 Expressive theme with dynamic color, light, dark and AMOLED (pure black surfaces, with selected items a little lighter so they stand out). The app's animations run at the app's own speed, regardless of the system animation scale. Pages draw under the system bars, titles scroll with the content and only a round back button stays fixed.
- Languages: English, Spanish and Portuguese (Brazil). The language follows Android: choose it in the system settings for the app (Android 13+) or the system language.
- Original adaptive launcher icon (the electrical battery symbol) with a monochrome layer, also shown in About.
- Privacy policy and terms in `docs/` (GitHub Pages), linked in the README and in the app.
- Project structure (`core` / `data` / `features`), CI workflow and R8 release build without obfuscation.

### Known issues
- What the charger offers, the device capacity from the system and the cycle count depend on the device and may not appear.
- The per-app list for a single hour can show less time than the real one for apps that were already open when the hour began.
