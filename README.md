# Clawd

Unofficial fan app: a living **Clawd** (Claude’s pixel crab) for Android — polished Claude-inspired UI, companion modes, and a home-screen widget.

> Not affiliated with Anthropic. Clawd and Claude are trademarks of Anthropic.

## Features

- **Stage presence** — soft glow, bob animation, mood cross-fades
- **Modes** — Live · Focus · Chill · Cheer · Night · Curious · Manual
- **Moods** — idle, happy, blink, sleepy, wave, typing, curious, think, celebrate, love
- **Open Claude** / **Send to Claude**
- **Home widget** — tap to cycle moods
- Signed **release CI** on `main`

## Art fidelity

Sprites rebuilt from the official Anthropic Clawd still (`claude.ai/images/clawd/core/Clawd-Still.png`):

- Body `#D87656`, shading `#BE684D`
- Square wide-set eyes, blocky body, four stubby legs
- Adaptive launcher icon uses the same pixel grid

## Package

`com.endroid.clawd`

## Build

```bash
./gradlew assembleDebug
./gradlew assembleRelease
```

## License

MIT for code. Mascot design inspired by Anthropic’s Clawd — fan use only.
