package net.jace007.jacesmegamod.worldgen;

import net.jace007.jacesmegamod.JacesMegaMod;
import net.jace007.jacesmegamod.block.JacesMMBlocks;
import net.jace007.jacesmegamod.worldgen.foliage.JacesMMNarrowFoliagePlacer;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;

public class JacesMMFeatures {
    // Feature --> Any Type of "build"
    // A Tree ==> Feature -> once Configured (you give values)
    // CF -> Describes HOW something looks like, how it is built.
    public static final ResourceKey<Feature>
            OVERWORLD_BALLOONITE_ORE_KEY = registerKey("overworld_ballonite_ore");

    public static final ResourceKey<Feature>
            ATOWN_TRUMPHWOOD_KEY = registerKey("atown_trumphwood");
    public static final ResourceKey<Feature>
            AARON_MULBERRY_KEY = registerKey("aaron_mulberry");
    public static final ResourceKey<Feature>
            ABBY_CHERRY_KEY = registerKey("abby_cherry");
    public static final ResourceKey<Feature>
            ABYSSAL_MANGROVE_KEY = registerKey("abyssal_mangrove");
    public static final ResourceKey<Feature>
            AGRABAH_CEDAR_KEY = registerKey("agrabah_cedar");




    public static void bootstrap(BootstrapContext<Feature> context) {
        RuleTest stoneReplaceables = new
                TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES);
        RuleTest deepslateReplaceables = new
                TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES);

        //context.register(OVERWORLD_BALLOONITE_ORE_KEY, new OreFeature(List.of(
        //                BlockReplacement.replace(stoneReplaceables,
        //                        JacesMMBlocks.BALLOONITE_ORE.get().defaultBlockState())),7));

        context.register(ATOWN_TRUMPHWOOD_KEY, new TreeFeature.Builder(
                BlockStateProvider.of(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG.get()),
                new StraightTrunkPlacer(6, 0, 0),
                BlockStateProvider.of(JacesMMBlocks.ATOWN_TRUMPHWOOD_LEAVES.get()),
                new JacesMMNarrowFoliagePlacer(ConstantInt.of(3), ConstantInt.of(2)),
                new TwoLayersFeatureSize(1, 0, 2),
                BlockStateProvider.holderOf(Blocks.GRASS_BLOCK)).build());

        context.register(AARON_MULBERRY_KEY, new TreeFeature.Builder(
                BlockStateProvider.of(JacesMMBlocks.AARON_MULBERRY_LOG.get()),
                new StraightTrunkPlacer(6, 0, 0),
                BlockStateProvider.of(JacesMMBlocks.AARON_MULBERRY_LEAVES.get()),
                new JacesMMNarrowFoliagePlacer(ConstantInt.of(3), ConstantInt.of(2)),
                new TwoLayersFeatureSize(1, 0, 2),
                BlockStateProvider.holderOf(Blocks.GRASS_BLOCK)).build());

        context.register(ABBY_CHERRY_KEY, new TreeFeature.Builder(
                BlockStateProvider.of(JacesMMBlocks.ABBY_CHERRY_LOG.get()),
                new StraightTrunkPlacer(6, 0, 0),
                BlockStateProvider.of(JacesMMBlocks.ABBY_CHERRY_LEAVES.get()),
                new JacesMMNarrowFoliagePlacer(ConstantInt.of(3), ConstantInt.of(2)),
                new TwoLayersFeatureSize(1, 0, 2),
                BlockStateProvider.holderOf(Blocks.GRASS_BLOCK)).build());

        context.register(ABYSSAL_MANGROVE_KEY, new TreeFeature.Builder(
                BlockStateProvider.of(JacesMMBlocks.ABYSSAL_MANGROVE_LOG.get()),
                new StraightTrunkPlacer(6, 0, 0),
                BlockStateProvider.of(JacesMMBlocks.ABYSSAL_MANGROVE_LEAVES.get()),
                new JacesMMNarrowFoliagePlacer(ConstantInt.of(3), ConstantInt.of(2)),
                new TwoLayersFeatureSize(1, 0, 2),
                BlockStateProvider.holderOf(Blocks.GRASS_BLOCK)).build());

        context.register(AGRABAH_CEDAR_KEY, new TreeFeature.Builder(
                BlockStateProvider.of(JacesMMBlocks.AGRABAH_CEDAR_LOG.get()),
                new StraightTrunkPlacer(6, 0, 0),
                BlockStateProvider.of(JacesMMBlocks.AGRABAH_CEDAR_LEAVES.get()),
                new JacesMMNarrowFoliagePlacer(ConstantInt.of(3), ConstantInt.of(2)),
                new TwoLayersFeatureSize(1, 0, 2),
                BlockStateProvider.holderOf(Blocks.GRASS_BLOCK)).build());

        // Ajay Alder
        //Alanth
        //Albon Willow
        //Alchemythorn Blackwood
        //Aleister Ash
        //Alex Redwood
        //Alexander Hawthorn
        //All Aboard Aspen
        //Allmen Oak
        //Allmighty Ironwood
        //Almirola Walnut
        //Alpha Dominion Oak
        //Alpine Apexwood
        //Amazonstar Ironwood
        //Amber Rosewood
        //Amberchord Honeywood
        //American Dragonwood
        //American Dreamwood
        //Animalfury Ironwood
        //Apokolips Oblivionwood
        //Applebrook
        //Archers Shadowwood
        //Asparagus Alder
        //Aspenthine
        //Astral Grove
        //Astromech Amberwood
        //Astroorbit Starwood
        //Aubryn Hollow
        //Audraflora Oak
        //Aurelia Grove
        //Avalanche Grove
        //Awesomeleaf Hickory
        //Axiom Starwood
        //Aztec Flamewood

        //Baby Redbud
        //Badbat Blackwood
        //Ballwyn
        //Bam Bam Maple
        //Bananaquake Baobab
        //Barkwood Bramble
        //Batshade Yew
        //Batthorn Yew
        //Baylor Stormwood
        //Bayoublush Magnolia
        //Bayoumere
        //Beast Hawthorn
        //Beastbloom Oak
        //Beastbreaker Ironwood
        //Beastforge Redwood
        //Beastveil Ashwood
        //Beautiful Things Birch
        //Bedard Blackicewood
        //Bedrock Bastionwood
        //Bedrock Rosewood
        //Belladonna Grove
        //Bellstorm Hickory
        //Benboi Birchwood
        //Berserker Birch
        //Beskar Ironwood
        //Beskarforge Ironwood
        //Binary Blazewood
        //Bitbloom Birch
        //Biteback Chromeheart
        //Black Abora
        //Black Stallion Hickory
        //Blackroot Vale
        //Blackthorn Davenport
        //Bladewing Sequoia
        //Blastbloom Oak
        //Blastfury Ironwood
        //Blazebark Redwood
        //Blazebloom Redwood
        //Bloodhorn Redwood
        //Bloodmoon Burrowwood
        //Blooming Jacaranda
        //Bluebell Charmwood
        //Blueberry Crumblewood
        //Blueforge Hickory
        //Bo-Lieve Birch
        //Boldheart Ironwood
        //Bourgeois Birch
        //Bowman Pine
        //Bratbloom Birch
        //Breakheart Ironwood
        //Briarcrest Ironwood
        //Briscoe Burnwood
        //Britney Birch
        //Brokechain Hickory
        //Brookstone Sequoia
        //Budweiser Redwood
        //Buescher Bluewood
        //Bunchberry Redwood
        //Burgerbloom Birch
        //Burnspark Maple
        //Burrenbark
        //Butterflybloom Willow
        //Buttonveil Bluewood

        //Canarysong Willow
        //Candied Cherrywood
        //Candyfloss Cottonwood
        //Caravan Olivewood
        //Carebloom Birch
        //Carmine Sanchezwood
        //Carnivalburst Cottonwood
        //Castilian Crownwood
        //Centaurian Starwood
        //Ceres Harvestwood
        //Changelingthorn Darkwood
        //Chaosweave Elderwood
        //Charming Crownwood
        //CheesyPoof Hickory
        //Christmas Fir
        //Cinderstone Ironwood
        //Cinderveil Ashwood
        //Cipherthorn Darkwood
        //Circusblood Crimsonwood
        //Claymore Ironwood
        //Cleves Crownwood
        //Clockwork Copperwood
        //Cloudcrest Cottonwood
        //Cloudrest Grove
        //Cobblepot Alder
        //Cobblepot Hickory
        //Coldwater Grove
        //Colossus Crimsonwood
        //Coluan Mindwood
        //Cookiecrumb Bluewood
        //Copeland Cedar
        //Coralhaven
        //Cosmic Staticwood
        //Creature Powerwood
        //Crimsoncloak Rosewood
        //Crumblethorn
        //Cursed Petal
        //Custer Chromewood

        //Dagobahroot Elderwood
        //Daisybloom Willow
        //Daisyfluff Willow
        //Dalmatianthorn Ebony
        //Darkshadow Ravenwood
        //Davenport Dynamo
        //Daybreak Sentinelwood
        //Deadshot Duskwood
        //Diamondfall Elm
        //Diamondveil Silverwood
        //Dirtydom Duskwood
        //DMD Dogwood
        //Dollhouse Hickory
        //Dowd Oak
        //Dragoncrest Sakura
        //Dragonfist Bamboo
        //Dragonrider Ashwood
        //Dreadflame Thornwood
        //Dreamspire Alder
        //Drowned Willow
        //Dunecrusher Acacia
        //Dunewatch
        //Dynamite Angelwood

        //Eclipse Grove
        //Eclipseheart Moonwood
        //Elder Mysticwood
        //Eliminationthorn Cypress
        //Elwood City Maple
        //Embercoil Cinderwood
        //Emeraldspell Thornwood
        //Emeraldstar Elm
        //Empress Ash
        //EST Glowwood Maple
        //Evercrest Elderwood
        //Extinctionthorn Blackwood

        //Fabflare Maple
        //Fabulous Hudson Hornbeam
        //Fazbloom Cottonwood
        //Fearless Bellawood
        //FedEx Nightfall Hickory
        //Fiestaheart Mahogany
        //Finster Fiddlewood
        //Fireflythorn Willow
        //Flair Maple
        //Flameheart Redwood
        //Flamewing Redwood
        //Flashfire Walnut
        //Flashflux Maple
        //Flayman Hawthorn
        //Forensicshade Cedar
        //Forgeflame Ironwood
        //Fox Willow
        //Foxmere
        //Fracture Birch
        //Frogspell Mosswood
        //Frostspark Aspen
        //Frostveil Silverwood
        //Fullcourt Ashwood

        //Gamma Rosewood
        //Gammaheart Ash
        //Geoheart Ironwood
        //Geysermaw Mangrove
        //Ghostwood Cedar
        //Giantheart Redwood
        //Giantwood Sequoia
        //Glassslipper Willow
        //Gloomwillow Duskwood
        //Glowgrain Aspen
        //Golden Cassidywood
        //Goldenjaguar Bloodwood
        //Goldflash Oak
        //Goodguy Bloodwood
        //Gothakon Gloomwood
        //Goththorn Rosewood
        //Gravehowl Darkwood
        //Griffinwood Elm
        //Grinshade Purpleheart
        //Gronckleforge Amberwood
        //Gruntwild Oak
        //Guardian Hickory
        //Gypsyfire Rosewood

        //Harkness Rowan
        //Hawkeye Hickory
        //Hearthbloom Willow
        //Hellfirethorn Ironwood
        //Hellfirethorn Redwood
        //Hellflame Emberwood
        //Hemric Hickory
        //Hexwood Rowan
        //Hitman Rosewood
        //Hocevar Hickory
        //Hoffergrove
        //Hollowfang Nightwood
        //Honeyhive Acacia
        //Hotmess Jadewood
        //Howlmoon Timber
        //Huddy Hickory
        //Huntress Pine

        //Ilott Ironwood
        //Impalaheart Blackwood
        //Incredible Ironwood
        //Interpol Shadowwood
        //Intimidator Ironwood
        //Ironbelly Bamboo
        //Ironclad Warwood
        //Ironhoof Mahogany
        //Ironjaw Bramblewood

        //Jadedthorn Ebony
        //Jellystone Honeyoak
        //Jesterthorn Birch
        //Jolene Rosewood
        //Jorgenson Blazeheart Hickory
        //Joybell Birch
        //Judas Ironwood

        //Kahndaq Thunderwood
        //Kairostrike Blackwood
        //Killer Frostwood
        //Kon-El Kryptowood
        //Koopaflame Ironwood
        //Kryptonite Redwood
        //Kurose Nightwood

        //LaJoie Lapwood
        //Liberty Grove
        //Liecheat Mahogany
        //Lone Wolf Walnut
        //Longfoot Bramblewood
        //Lunaticthorn Ironwood
        //Lycan Hollow
        //Lyrelm

        //Madking Ironwood
        //Madrigal Magnolia
        //Madrigal Mahogany
        //Magmacrown Ironwood
        //Malukas Turbofir
        //Mapleleaf Sniperwood
        //Marinth Oak
        //Maskthorn Ebony
        //McDavid Swiftwood
        //Midnightglass Willow
        //Midnightpirouette Wisteria
        //Mindspire Walnut
        //Moltenmasquerade Ironwood
        //Monaco Flamewood
        //Monday Night Mayhemwood
        //Monsooncrest Willow
        //Monsterfury Ironwood
        //Moonburrow Silverwood
        //Moonclaw Ash
        //Moonfang Nightwood
        //Moonlight Magnolia
        //Moonlit Hendrickwood
        //Moonlit Magnolia
        //Moonmane Mahogany
        //Moonmane Rosewood
        //Moonveil Aspen
        //Morningstar Magnolia
        //Murphy Ironwood
        //Mystery Orchidwood

        //Nabu's Astralwood
        //Nahasemere
        //Natural Goldheart Oak
        //Necroshade Darkwood
        //Necroshade Yew
        //Neonpulse Cherrywood
        //Nightwing Starwood
        //Nilegold Acacia
        //NoCaped Couturewood
        //Noirglam Rosewood
        //Nothing But Netwood

        //Olympian Rosebloom
        //OneforAll Evergreen
        //Oracle Elm
        //Ordinaryheart Rosewood
        //Ossuary Thornwood
        //Outlaw Hickory
        //Overdrive Ash
        //Owlspire Cedar

        //Paleheart Thornwood
        //Palou Walnut
        //Panama City Pine
        //Paradoxlight Yew
        //Partyhat Blossomwood
        //Peacemaker Ironwood
        //Peacockveil Wisteria
        //Pennyhurst
        //Petropolus Cedar
        //Phantomglow Wisteria
        //Phantomtide Yew
        //Phenombark
        //Phoenix Redwood
        //Pink Ponywood
        //Pinkcloud Cottonwood
        //Pistonrage Ironwood
        //Pixiebolt Willow
        //Pleasant Peachtree
        //Poisonheart Ebony
        //Polaris Ironwood
        //Powerhouse Ebony
        //Prismbloom Amethystwood
        //Prismveil Chameleonwood
        //Prismwood Ash
        //Profiler's Mahogany
        //Prospector's Frostpine
        //Protocolwood Goldleaf
        //Puppetbound Weeping Willow

        //Quahog Quillwood

        //Rageflare Bloodwood
        //Rainshadow Cedar
        //Readstorm Maple
        //Recoverybloom Willow
        //Red Deathwood
        //Redford Redspire
        //Redline Maple
        //Redriot Ironwood
        //Redthorn Grove
        //Renaissance Goldwood
        //Reverseflash Thornwood
        //Ricciardo Cypress
        //Ro'Meave Frostwood
        //Robinwood Rowan
        //Royalcrest Goldwood
        //Rubblewood Bedrock
        //Ruckus Canyon Redwood

        //Sailorstorm Sequoia
        //Sainz Sycamore
        //Sanchez Sandalwood
        //Santiago Speedwood
        //Schuyler Rosewood
        //Seabreeze Driftwood
        //Secondcity Ironwood
        //Serpentcrest Yew
        //Seville Spruce
        //Shadowbolt Spruce
        //Shadowdeal Ebony
        //Shadowflare Blackwood
        //Shadowstrike Mahogany
        //Shatterquake Ironwood
        //Shepherdess Willow
        //Showoff Shimmerwood
        //Silentstalker Darkwood
        //Silkenwhip Willow
        //Silkshadow Willow
        //Silveredge Ironwood
        //Simpsonhurst
        //Skatebloom Maple
        //Skateboard Spruce
        //Skategrave Yew
        //Skybison Cloudwood
        //Skyspike Maple
        //Sleepingbeauty Moonwood
        //Slugspark Copperwood
        //Smithstorm Hickory
        //Snowblossom Maple
        //Snowcourt Birch
        //Sokovian Shadowwood
        //Sonicpulse Wisteria
        //Spearfall Ironwood
        //Specterdrift Willow
        //Spiderlily Birch
        //Spinaroonie Hickory
        //Spineshard Azurewood
        //Sporeveil Mushroomwood
        //Starborn Oak
        //Starforge Grove
        //Starfury Mahogany
        //Starkshock Redwood
        //Starlance Ironwood
        //Starlight Grove
        //Starr Redwood
        //Starstruck Spruce
        //Stormstrike Ironwood
        //Stormwing Silverwood
        //Strangetown Nightshade
        //Strangetown Starbloom
        //Strongbloom Ironwood
        //Sugarthorn
        //Sunbeam Spruce
        //Sunset Valley Hickory
        //Sunsetblush Rosewood
        //Swampgoddess Cypress
        //Swiftfang Duskwillow
        //Symbioteheart Blackwood

        //Tangleveil Willow
        //Tano Hickory
        //Tatooine Ironwood
        //Techsprout Timber
        //Tempestcrest Silverwood
        //Tempestecho Sequoia
        //Thicket Elm
        //Thingstone Oak
        //Thunder Vale
        //Thunderbark Spruce
        //Thunderbloom Cherry
        //Thundercurrent Driftwood
        //Thunderheart Oak
        //Thunderthane Redwood
        //Tidalanchor Oak
        //Tidalmonarch Frostwood
        //Tidebreaker Mangrove
        //Tidescorch Ironwood
        //Titanstar Rowan
        //Treetop Maple
        //Triadfang Bloodwood
        //Tulgeywood
        //Twinflame Emberwood

        //Umbracrest Ebonywood
        //Underworld Obsidianwood
        //Uppercrust Gilded Oak

        //Vampire Rosewood
        //Vampire Vatorewood
        //Van Helsing Yew
        //Vega Royalewood
        //Velvetheart Rosewood
        //Venomclaw Blackthorn
        //Venomscale Blackthorn
        //Venomwood
        //Very Nice Yew
        //Vibewave Redwood
        //Victorybloom Maple
        //Vigilante Hickory
        //Vioak
        //Voltstrike Aspen

        //Wabbitwarden Hickory
        //Wabbitwood Willow
        //Wallerstone
        //Wayne Oak
        //Webslinger Willow
        //Webweaver Willow
        //Wedgiewood Birch
        //Whispering Casita Mahogany
        //Whisperwillow
        //Whoville Starbloom
        //Wickedrose Maple
        //Wiggins Willow
        //Wiggumwood Walnut
        //Wildcat Oak
        //Wildheart Redwood
        //Wilkins Willow
        //Winterguard Yew
        //Wonderbloom Goldenwood
        //Wonderfin Coralwood
        //Wonderland Willow
        //Wookieebark Redwood

        //Yes Oak

        //Zatara Spellwood
        //Zelko Venomwood



    }

    public static ResourceKey<Feature> registerKey(String name) {
        return ResourceKey.create(Registries.FEATURE, Identifier.fromNamespaceAndPath(JacesMegaMod.MOD_ID, name));
    }
}