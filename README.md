# WebUntisNotifier

Send notifications when lessons are changed in WebUntis, because they dont seem to be able to do that themselves.

## Todo
- [ ] More notification providers
- [x] Support for Lesson Messages
- [x] Make the Lesson Start times configurable
- [ ] Detect Moved lessons
- [x] Public docker containers

## Config

- Set debug logs enabled via `LOG_LEVEL=DEBUG` environment variable.
- Enable file logging via `LOG_FILE` environment variable (e.g. `LOG_FILE=logs/untis-notifier.log`). Log files are rotated daily and kept for `LOG_MAX_HISTORY` days (default 14).
- Disable notifications for certain lesson times via `ignoredLessons` in `config.json`, e.g. Thursday lessons 7 and 8:
  ```json
  "ignoredLessons": [{ "day": "THURSDAY", "lessons": [7, 8] }]
  ```

## License

As long as not stated otherwise, WebUntis Notifier is licensed under the GNU Affero General Public 
License, version 3, which can be found at https://www.gnu.org/licenses/agpl-3.0.en.html.