# Bouncing Steve

**마인크래프트 엔티티를 박자에 맞춰 통통 튀게 만드는 클라이언트 모드입니다.**

[English README](README.md)

Bouncing Steve는 Minecraft Java Edition 1.21.1용 Fabric 모드입니다.
3인칭 플레이어와 여러 몹 등 지원되는 엔티티가 같은 박자에 맞춰 납작해지고,
늘어나고, 살짝 뛰어오릅니다.

음악 재생이나 오디오 자동 감지 기능은 포함하지 않습니다. 외부에서 음악을
재생하고 BPM을 조절한 다음, 강박에 맞춰 `B`를 눌러 애니메이션을 동기화합니다.

## 주요 기능

- 모든 적용 대상이 공유하는 하나의 박자 시계
- 부드러운 압축·늘어남·점프 애니메이션
- 수동 박자 재동기화
- `30`~`300` BPM 범위에서 1씩 조절
- 클라이언트에서 효과 켜기/끄기
- 히트박스, 이동, 전투, 서버 상태에 영향을 주지 않는 렌더링 전용 효과
- 서버 설치 불필요

## 요구 사항

| 구성 요소 | 버전 |
|---|---:|
| Minecraft: Java Edition | `1.21.1` |
| Java | `21` 이상 |
| Fabric Loader | `0.19.3` 이상 |
| Fabric API | `0.116.14+1.21.1` |

Bedrock Edition, 모바일, 콘솔에서는 사용할 수 없습니다.

## 조작법

| 기본 키 | 기능 |
|---|---|
| `B` | 지금 순간을 박자의 착지/압축 시점으로 다시 맞춤 |
| `V` | 효과 켜기/끄기 |
| `[` | BPM 1 감소 |
| `]` | BPM 1 증가 |
| `F5` | 자신의 모델을 보기 위해 3인칭으로 전환 |

기본 BPM은 `130`입니다. 키는 다음 메뉴에서 바꿀 수 있습니다.

```text
설정 > 조작 > 키 지정 > Bouncing Steve
```

슬래시 명령어는 없습니다. BPM과 효과 활성화 상태는 게임을 다시 실행하면
기본값으로 돌아갑니다.

### 음악과 맞추기

1. 외부 플레이어에서 음악이나 영상을 재생합니다.
2. 강한 첫 박자에 `B`를 누릅니다.
3. 몇 박자 동안 애니메이션이 점점 어긋나는지 확인합니다.
4. 애니메이션이 음악보다 빠르면 `[`를 누릅니다.
5. 애니메이션이 음악보다 느리면 `]`를 누릅니다.
6. BPM 조절 후 강박에 맞춰 `B`를 다시 누릅니다.

## 설치

현재 저장소는 소스 프로젝트를 제공합니다.

1. Java 21을 설치합니다.
2. 아래 방법으로 모드를 빌드합니다.
3. Minecraft 1.21.1용 Fabric Loader를 설치합니다.
4. Fabric API `0.116.14+1.21.1`을 준비합니다.
5. Fabric API와 `bouncing-steve-1.0.0.jar`를 Minecraft의 `mods` 폴더에
   넣습니다.
6. Fabric 1.21.1 프로필을 실행합니다.

Windows의 기본 `mods` 폴더는 다음 위치입니다.

```text
%APPDATA%\.minecraft\mods
```

`-sources.jar`로 끝나는 파일은 개발 도구용이므로 게임에 넣지 마세요.

## 소스에서 빌드

Gradle Wrapper가 포함되어 있으므로 Gradle을 따로 설치할 필요가 없습니다.

### Windows

```powershell
git clone https://github.com/LuaBerry/bouncing_steve.git
cd bouncing_steve
.\gradlew.bat clean build
```

### macOS / Linux

```bash
git clone https://github.com/LuaBerry/bouncing_steve.git
cd bouncing_steve
chmod +x gradlew
./gradlew clean build
```

게임에 설치할 JAR은 다음 위치에 생성됩니다.

```text
build/libs/bouncing-steve-1.0.0.jar
```

개발용 Minecraft 클라이언트 실행:

```powershell
.\gradlew.bat runClient
```

macOS 또는 Linux에서는 `./gradlew runClient`를 사용합니다.

## 애니메이션 조절

현재 값은 다음과 같습니다.

| 항목 | 범위 |
|---|---:|
| 세로 크기 | `0.62` ~ `1.13` |
| 가로 크기 | `1.75` ~ `0.94` |
| 최대 상승 높이 | `0.10` 블록 |

값을 바꾸려면 다음 파일을 수정합니다.

```text
src/client/java/dev/lua/bouncingsteve/BounceAnimation.java
```

기본 BPM과 조절 범위는 다음 파일에 있습니다.

```text
src/client/java/dev/lua/bouncingsteve/BounceController.java
```

## 적용 범위

`LivingEntityRenderer`를 사용하는 대상에 렌더링 변환을 적용합니다. 3인칭
플레이어 모델, 여러 몹, 아머스탠드와 모델에 붙는 일부 렌더 레이어가 포함됩니다.

현재 적용되지 않는 대상:

- 1인칭 손과 들고 있는 아이템
- 바닥에 떨어진 아이템
- 보트와 광산 수레
- 화살 등 투사체
- 블록과 블록 엔티티
- 파티클

효과는 모드를 설치한 클라이언트 화면에만 보입니다. 다른 플레이어도 효과를
보려면 각자 모드를 설치해야 합니다.

## 영감과 저작권 안내

이 프로젝트는 **Bouncing Yaris** 밈과
[Need for Speed로 재현한 영상](https://www.youtube.com/watch?v=MzS1v115Wa4)에서
영감을 받았습니다. 원본 영상, 음악, 게임 애셋, 차량 애셋은 저장소에 포함하지
않습니다.

Bouncing Steve는 비공식 팬 프로젝트이며 관련 원작자, Toyota,
Electronic Arts, Mojang Studios, Microsoft, Fabric 프로젝트의 공식 제품이
아니며 이들의 보증을 받지 않습니다.

## 라이선스

Copyright (C) 2026 Lua.

이 프로젝트는 [GNU General Public License v3.0 only](LICENSE),
SPDX 식별자 `GPL-3.0-only`로 배포합니다.

포함된 Gradle Wrapper 구성 요소에는 원 배포처의 라이선스 고지가 그대로
적용됩니다.
