# Android Projects

[![CI](https://github.com/halilozel1903/AndroidProjects/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/AndroidProjects/actions/workflows/ci.yml)

The two classic Android layouts next to each other: `LinearLayout` and `RelativeLayout`, written in XML with a comment at every step.

## Screenshots

| LinearLayout | RelativeLayout |
| :---: | :---: |
| <img src="docs/screenshots/linear.png" width="220" alt="LinearLayout"> | <img src="docs/screenshots/relative.png" width="220" alt="RelativeLayout"> |

## The layouts

| Layout | How it places its children | File |
| --- | --- | --- |
| `LinearLayout` | One after the other, in a column or a row. `layout_weight` shares the space that is left | [linear_layout.xml](app/src/main/res/layout/linear_layout.xml) |
| `RelativeLayout` | Relative to the parent (`layout_centerInParent`) or to another child (`layout_toEndOf`) | [relative_layout.xml](app/src/main/res/layout/relative_layout.xml) |

For a new screen, `ConstraintLayout` or Jetpack Compose is the better choice today. These two are still in a lot of code, so they are good to know. The app itself shows the XML files in Compose with [`AndroidView`](app/src/main/java/com/halil/ozel/androidprojects/MainActivity.kt).

## Run it

Open the project in a current Android Studio and run the `app` configuration, or build it from the command line with JDK 21:

```bash
git clone https://github.com/halilozel1903/AndroidProjects.git
cd AndroidProjects
./gradlew installDebug
```

## Support

If this project helped you, you can [buy me a coffee](https://www.buymeacoffee.com/halilozel1903).

## License

MIT, see [LICENSE](LICENSE).
