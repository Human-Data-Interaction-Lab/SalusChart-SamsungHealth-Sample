# SalusChart Samsung Health sample

A Jetpack Compose recreation of Samsung Health using SalusChart 0.1.6 and sample data.

The updated home screen follows the references in `samsung-health-updated/`: a blue-to-gold background, category shortcuts, rounded cards, and a mix of compact and full-width tiles. Tap **Edit home** (or the top-right menu) to resize cards and move them earlier in the layout. Category shortcuts filter the cards. Tap Heart rate, Sleep, Steps, or Stress to open their detail screen.

The updated heart rate screen follows `8.png`, with Time / Day / Week / Month views, magenta SalusChart range bars, a walking record, related-data tiles, and chart height zoom. Periods display illustrative sample data. The home heart rate chart also uses SalusChart. Sleep, steps, and stress detail screens retain their existing design.

Home layout preferences and water entries survive configuration changes within the current activity; they are not stored across app restarts. Related-data tiles and bottom navigation are visual presentation elements.

Build with `./gradlew :app:assembleDebug`.

Home chart corrections: Energy score and stress use SalusChart neutral bar tracks and score dots; sleep uses MinimalSleepStageChart; water uses seven SalusChart mini bars; body composition uses three separate SalusChart segmented bars with values and changes, following the supplied references. The layout remains a recreation with adaptable compact sizes, rather than a pixel-exact copy of every Samsung Health card.
