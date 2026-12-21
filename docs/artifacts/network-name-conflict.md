# Network Name Conflict

In `v1.1.0`, tooltips were added to display the name of the network when hovering a logistics block. This document goes over to document this implementation, explaining how it works, how it was made and the potential issues.

## How does it work?

Currently, when creating a logistics network, Create generates a random [UUID](https://en.wikipedia.org/wiki/Universally_unique_identifier). This value is used to identify and differentiate networks.

Sadly, these values are not human readable. It is not feasible for a human to be able to remember a value like `c1631848-80a6-4a1d-a9d1-036a4891c639`, even less to differentiate two values.

This mod converts theses into human-readable identifiers. It uses the format `[ADJECTIVE] [NOUN]`, and allows players to easily recognize and differentiate two values. For example, a potential identifier could be `Awesome Bat`.

Fortunately, the mod does not come with an enormous list of potential identifiers. Instead, a list of `256` adjectives and `256` nouns were bundled. Whenever a network name is needed, the mod picks the first and last byte of the UUID, transforms them into indexes, and joins the adjective and noun at the given indexes.

This type of data is meant to be unique and have an unlikely chance of two instances having the same value. 

## Why is it an issue?

The strength of the UUID format is that it is **very unlikely** that two instances share the same value. To quote Wikipedia[^1](https://en.wikipedia.org/wiki/Universally_unique_identifier#Collisions):

> The probability to find a duplicate within 103 trillion properly-generated version-4 UUIDs is one in a billion.

However, the human-readable identifier is way more frail. Currently, there are a total of `65536` possible identifiers. The smaller range ultimately means that it is more likely to find a duplicate identifier.

## Is it likely?

From testing, it becomes an issue when the number of networks used goes around `25`.

An important note is to consider the likeliness of said scenario in a real game. Usually, players will only build one or two networks close to each other. At these scales, it is unlikely to have a collision.

## How were words chosen?

Nouns were taken from [Minecraft's data](https://github.com/PrismarineJS/minecraft-data/tree/master/data/pc/1.21.11) and [Create's data](https://github.com/Creators-of-Create/Create/blob/mc1.21.1/dev/src/generated/resources/assets/create/lang/en_us.json). Generally, blocks, entities and items were prioritized over biomes. It is much more difficult to add a coherent adjective to a general concept than to a specific thing.

Adjectives were taken from [a list of available adjectives](https://gist.github.com/zakrywilson/ac4a29535d1e70a71555bc7f41375610). Words that were too similar like `small` and `smallest` were filtered out to have uniqueness. The remaining words were then ranked using [Google Books's Ngrams](https://books.google.com/ngrams/) to remove any archaic words. There was also a manual work to remove sensitive and degrading words to keep the fun of the game.
