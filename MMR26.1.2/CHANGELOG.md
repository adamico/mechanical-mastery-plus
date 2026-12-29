# Changelog

## Unreleased

## 0.0.8

- EMI shows how the Pelican makes the Vital Essence, on the Vital Essence and on the Pelican; the page failed to load. It comes with Mechanical Mastery Reborn Core 0.3.1 (#379).

### Mods

- Updated Mechanical Mastery Reborn Core: `mechanicalmasteryreborn-0.3.0.jar` → `mechanicalmasteryreborn-0.3.1.jar`

## 0.0.7

- Mechanical Mastery Reborn Core 0.3.0 replaces 0.2.0: it brings the Pelican, the Homunculus, the Vital Spark, the Wave Caller and food quality through life's chain, which the pack's recipes, Shop and manual already count on, and it is the version made for Craftworks 0.11.7 and later.
- Belts, pipes, ladders and chains start a stretch with a key of its own, **Stretch**, `N` by default, instead of a sneak-click: press it at a block to start, again to add an anchor, and in the air to clear it; a click lays it as before. A sneak-click now places one block, as vanilla does. It comes with Groundworks 0.8.0, which a client and its server must both have (5thlayer/groundworks#89). Beltworks 0.6.0, Craftworks 0.11.8, Fieldworks 0.8.0, Pipeworks 0.5.0 and Wireworks 0.7.1, which require it, replace the older releases.
- Beltworks 0.5.10 replaces 0.5.9: a loader whose source pauses, such as one fed by a Harvester, loads at its belt's start again instead of behind the last item down the belt, so the belt no longer fills backwards from its far end.
- TimberReplant and Spice of Life: Carrot Edition join the pack. Beltworks 0.5.9, Craftworks 0.11.7, Pipeworks 0.4.3 and Wireworks 0.7.0 replace the older releases, and EpheroLib, which no mod needs, leaves.
- Food keeps its quality through life's chain: the Cooking Pot, the Artisan Press and the Assembler give what they make the average quality of the food that went in. Agritech's planters grow better crops on better soil and fertilizer, and an Animal Pen's eggs, milk, wool and meat are better the better its animals were last fed (#365).
- An Assembler takes food of another quality than its input holds, by pipe or by shift-click: the input holds both at their average quality, where it used to refuse it. A product with no room at its own quality goes onto the held stack of it nearest its quality, where the Assembler used to stall with room left (#372).
- Food spoils, life played or not, by spoil class: raw food rots into rotten flesh in about 10 minutes, ingredients and any other food in about 20, the Cooking Pot's meals in about an hour, and a few preserved goods (honey, dried kelp, smoked ham, Pantry's cheese, tofu and flatbread, golden food) never. Only Cooking for Blockheads' fridge keeps food: it ages at a quarter of the rate, and not at all with an ice unit. A shulker box no longer keeps it (#363).
- Neo Vitae leaves the pack, and Agritech Evolved, Farmer's Delight (the 26 Neo Ver port), Animal Pens, Pantry for Blockheads, Cooking for Blockheads, Refined Cooking, Spoiled and Quality Food come in for life's food factory. The Advanced mix trades the Ara Vitae and Hellfire Forge for a Basic Planter, an oak Animal Pen, an Artisan Press and a Cooking Pot; the Basic mix loses the Tabula Rasa. The mixes take what those machines recycle into, and the Cooking Pot recycles into a bucket, not a water bucket. The Pelican makes the Vital Essence, from meals, in place of the Ara Vitae.
- The Shop no longer sells raw ores, coal or redstone one at a time: they come from a mix, or from the ore blocks the money Permit opens.
- The Shop prices crude oil as a consumable, as it does lava: $5 a bucket in place of $500.
- The Shop buys every Transmuted Essence for $2000, in place of $60 (Galvanic), $1500 (Warding), $340 (Vital) and $50 (Aureate): the price pays for the time a chain takes to set up, not for its inputs, and is the same for all four since the challenges are taken in any order.
- The Galvanic, Warding and Aureate Essences each take a minute on a tier-1 Assembler, in place of ten seconds, so one Assembler fills a quota in minutes and a team that wants it sooner builds more.
- A Galvanic Essence takes half the reformations: a Salt or Sulfur Galvanic Charge takes 2 Reformed Salt or Sulfur in place of 4, each reformed from one salt or sulfur in place of two, in 7 seconds in place of 10, for 400 mercury flux in place of 200. One Reformation Array now feeds one Assembler, about one essence a minute, for the same FE (#342).
- A Warding Essence takes one Charged Rift Shard, in place of two, so the Assault's Rift Shards keep one Assembler sealing about one essence a minute (#343).

- The Shop sells soul sand, at $2000 like soul soil, since nothing else in the pack gives it.

### Mods

- Added Agritech: Evolved (ATE) (`agritechevolved-2.2.0.7-neoforge-mc26.1.2.jar`)
- Added Animal Pens (`animal_pen-neoforge-26.1-2.5.2.jar`)
- Added Cooking for Blockheads (`cookingforblockheads-neoforge-26.1.2-26.1.2.6.jar`)
- Added Farmer's Delight 26 Neo Ver (`FarmersDelight-26.1.2-1.3.3-fix8.jar`)
- Added Pantry for Blockheads (`pantryforblockheads-neoforge-26.1.2-26.1.2.8.jar`)
- Added Quality Food (`quality_food-26.1.2-2.4.7.jar`)
- Added Refined Cooking (`refinedcooking-neoforge-26.1.2-7.3.1.jar`)
- Added Spice of Life: Carrot Edition (`solcarrot-26.1-1.19.0.jar`)
- Added Spoiled (`Spoiled-neoforge-26.1.2-12.1.0.jar`)
- Added TimberReplant(Fabric/Forge/NeoForge) (`TimberReplant-4.4.0.jar`)
- Updated Beltworks: `beltworks-0.5.7.jar` → `beltworks-0.6.0.jar`
- Updated Fieldworks: `fieldworks-0.7.2.jar` → `fieldworks-0.8.0.jar`
- Updated Groundworks: `groundworks-0.7.1.jar` → `groundworks-0.8.0.jar`
- Updated kc00l's Craftworks: `craftworks-0.11.5.jar` → `craftworks-0.11.8.jar`
- Updated kc00l's Pipeworks: `pipeworks-0.4.2.jar` → `pipeworks-0.5.0.jar`
- Updated Mechanical Mastery Reborn Core: `mechanicalmasteryreborn-0.2.0.jar` → `mechanicalmasteryreborn-0.3.0.jar`
- Updated Wireworks: `wireworks-0.6.8.jar` → `wireworks-0.7.1.jar`
- Removed Neo Vitae

## 0.0.6

- A Mold is made three times as fast, so one Assembler making Molds keeps three casting copper, iron and gold busy.

- The Shop sells clay balls in place of clay, 16 for $5, since nothing in the pack automates breaking clay into balls.

## 0.0.5

- The Shop sells clay, 16 blocks for $20, as it sells sand.

## 0.0.4

- Groundworks 0.7.1: a sheet holding a Blueprint is told from paper: it is named Blueprint, glints, and its tooltip says Copy or Cut, how many blocks it holds and the box's size, and "Pasting air" when set to; a blank sheet with a Corner stored says where. A sheet stamped by 0.7.0 catches up the first time it is held (5thlayer/groundworks#87).

### Mods

- Updated Groundworks: `groundworks-0.7.0.jar` → `groundworks-0.7.1.jar`

## 0.0.3

- The manual's Overproduction section tells the threat as falling behind C.O.D., not as its essence doing harm, so keeping or voiding essence is no danger; the danger is the reset, which loses what the Port has taken and makes the attempt's Transmuted Essence stale. The C.O.D. page says the same in a line (#321).
- The money challenge mints copper, iron and gold on the Assembler, locked until the team starts the challenge as every chain is, and kept past a reset but not a stop: an ingot melts with lava into molten metal, which carries the lava's rock as dross, the molten metal is cast in a Mold, and the cast is cooled with water and knocked out into that metal's Coin and Burnt Sand, which holds the dross. Burnt Sand washes back into sand, and sand and clay with water make the next Mold. Every step takes a fluid, so the Personal Assembler plans none of it (#320).
- The Shop prices lava as a consumable, $5 a bucket in place of $1000, and no longer buys it back, since only the Shop gives it. The Galvanic, Warding and Vital Essences sell for more than what their chains spend making them and under twice that, in place of $2500 each: $4.50, $1500 and $340. The Shop no longer buys any fluid: Essentia Vitae, liquified experience, sal ammoniac and superheated steam go, so a chain's fluids go into its essence rather than being sold. So a won chain's extras are a profit at full price and a loss at the money handicap's half (#319).
- The Aureate Essence is minted, not bought: coins of all three metals are sealed into one on the Assembler, and copper and iron coins exchange up, two copper for an iron and three iron for a gold, at a loss against their metal. An Aureate sealed during the money challenge carries its attempt, so a reset makes it stale. The Shop no longer sells the Aureate and buys it as it buys the other three, for $50 under the money Permit, and never buys a coin. The Manual's money page tells the mint's steps (#323).
- Craftworks 0.11.5: the CurseForge app no longer installs official EMI's 1.21.1 jar beside the pack's EMI port (5thlayer/craftworks#69), and a world no longer fails to load when a mod's item throws as Craftworks asks whether it is a filled bucket.

### Mods

- Updated kc00l's Craftworks: `craftworks-0.11.3.jar` → `craftworks-0.11.5.jar`

## 0.0.2

- The pack has a title screen of its own: its island and essences behind the pack's title, the menu's buttons in its colours, the pack's version, a link to report a bug, and its name and Quintessence on the game's window (FancyMenu).

### Mods

- Added FancyMenu (`fancymenu_neoforge_3.9.14_MC_26.1.2.jar`)
- Added Konkrete (`konkrete_neoforge_1.10.1_MC_26.1.1.jar`)
- Added Melody (`melody_neoforge_1.0.16_MC_26.1.1.jar`)

## 0.0.1

- A server leaves out the client-only mods: rendering, sound, tooltip, camera and menu mods, and the libraries only they need.
- Craftworks 0.11.3: a new server's first start no longer logs a `NullPointerException` from Craftworks' config (5thlayer/craftworks#84).
- Voidworks 0.2.2: its Jade plugin loads on a dedicated server, so a player joining one sees Voidworks' Jade lines; 0.2.1 logged "Failed to load plugin from Voidworks" there (5thlayer/voidworks#137, found in #277).
- Fieldworks 0.7.2: Jade shows an ore block's remaining amount and its requirement line on a dedicated server too (5thlayer/fieldworks#56).
- Gearworks 0.2.3: the suit's FE reading can be pushed in from its corner by the `energyHud` client config's `offsetX` and `offsetY`, to clear another mod's HUD text (5thlayer/gearworks#25).
