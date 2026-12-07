package net.jace007.jacesmegamod.datagen.custom;

import net.jace007.jacesmegamod.block.JacesMMBlocks;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public class JacesMMSignModelGenerator {

    public static void register(BlockModelGenerators blockModels) {

        // A-Town Trumphwood
        registerSignModels(
                blockModels,
                JacesMMBlocks.ATOWN_TRUMPHWOOD_SIGN.get(),
                JacesMMBlocks.ATOWN_TRUMPHWOOD_WALL_SIGN.get(),
                JacesMMBlocks.ATOWN_TRUMPHWOOD_HANGING_SIGN.get(),
                JacesMMBlocks.ATOWN_TRUMPHWOOD_WALL_HANGING_SIGN.get());

        // Aaron Mulberry
        registerSignModels(
                blockModels,
                JacesMMBlocks.AARON_MULBERRY_SIGN.get(),
                JacesMMBlocks.AARON_MULBERRY_WALL_SIGN.get(),
                JacesMMBlocks.AARON_MULBERRY_HANGING_SIGN.get(),
                JacesMMBlocks.AARON_MULBERRY_WALL_HANGING_SIGN.get());

        // Abby Cherry
        registerSignModels(
                blockModels,
                JacesMMBlocks.ABBY_CHERRY_SIGN.get(),
                JacesMMBlocks.ABBY_CHERRY_WALL_SIGN.get(),
                JacesMMBlocks.ABBY_CHERRY_HANGING_SIGN.get(),
                JacesMMBlocks.ABBY_CHERRY_WALL_HANGING_SIGN.get());

        // Agrabah Cedar
        registerSignModels(
                blockModels,
                JacesMMBlocks.AGRABAH_CEDAR_SIGN.get(),
                JacesMMBlocks.AGRABAH_CEDAR_WALL_SIGN.get(),
                JacesMMBlocks.AGRABAH_CEDAR_HANGING_SIGN.get(),
                JacesMMBlocks.AGRABAH_CEDAR_WALL_HANGING_SIGN.get());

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

    private static TextureMapping signTexture(Material material) {
        return new TextureMapping()
                .put(TextureSlot.ALL, material)
                .put(TextureSlot.PARTICLE, material);
    }

    private static TextureMapping signTexture(Block block) {
        return signTexture(TextureMapping.getBlockTexture(block));
    }

    private static void registerSignModels(
            BlockModelGenerators blockModels,
            Block sign,
            Block wallSign,
            Block hangingSign,
            Block wallHangingSign
    ) {

        // Standing sign
        var sign0 = BlockModelGenerators.plainVariant(
                blockModels.createSuffixedVariant(
                        sign, "_0", ModelTemplates.SIGN_ROT_0,
                        ignored -> signTexture(sign)));

        var sign1 = BlockModelGenerators.plainVariant(
                blockModels.createSuffixedVariant(
                        sign, "_1", ModelTemplates.SIGN_ROT_1,
                        ignored -> signTexture(sign)));

        var sign2 = BlockModelGenerators.plainVariant(
                blockModels.createSuffixedVariant(
                        sign, "_2", ModelTemplates.SIGN_ROT_2,
                        ignored -> signTexture(sign)));

        var sign3 = BlockModelGenerators.plainVariant(
                blockModels.createSuffixedVariant(
                        sign, "_3", ModelTemplates.SIGN_ROT_3,
                        ignored -> signTexture(sign)));


        // Wall sign
        Identifier wallSignModel = blockModels.createSuffixedVariant(
                wallSign,
                "",
                ModelTemplates.WALL_SIGN,
                material -> signTexture(sign)
        );

        blockModels.createRotatedVariantBlock(wallSign, wallSignModel);


        // Hanging sign
        var hanging0 = BlockModelGenerators.plainVariant(
                blockModels.createSuffixedVariant(
                        hangingSign, "_0", ModelTemplates.HANGING_SIGN_ROT_0,
                        ignored -> signTexture(hangingSign)));

        var hanging1 = BlockModelGenerators.plainVariant(
                blockModels.createSuffixedVariant(
                        hangingSign, "_1", ModelTemplates.HANGING_SIGN_ROT_1,
                        ignored -> signTexture(hangingSign)));

        var hanging2 = BlockModelGenerators.plainVariant(
                blockModels.createSuffixedVariant(
                        hangingSign, "_2", ModelTemplates.HANGING_SIGN_ROT_2,
                        ignored -> signTexture(hangingSign)));

        var hanging3 = BlockModelGenerators.plainVariant(
                blockModels.createSuffixedVariant(
                        hangingSign, "_3", ModelTemplates.HANGING_SIGN_ROT_3,
                        ignored -> signTexture(hangingSign)));

        // Attached hanging sign
        var attached0 = BlockModelGenerators.plainVariant(
                blockModels.createSuffixedVariant(
                        hangingSign, "_attached_0", ModelTemplates.ATTACHED_HANGING_SIGN_ROT_0,
                        ignored -> signTexture(hangingSign)));

        var attached1 = BlockModelGenerators.plainVariant(
                blockModels.createSuffixedVariant(
                        hangingSign, "_attached_1", ModelTemplates.ATTACHED_HANGING_SIGN_ROT_1,
                        ignored -> signTexture(hangingSign)));

        var attached2 = BlockModelGenerators.plainVariant(
                blockModels.createSuffixedVariant(
                        hangingSign, "_attached_2", ModelTemplates.ATTACHED_HANGING_SIGN_ROT_2,
                        ignored -> signTexture(hangingSign)));

        var attached3 = BlockModelGenerators.plainVariant(
                blockModels.createSuffixedVariant(
                        hangingSign, "_attached_3", ModelTemplates.ATTACHED_HANGING_SIGN_ROT_3,
                        ignored -> signTexture(hangingSign)));


        // Wall hanging sign
        Identifier wallHangingSignModel = blockModels.createSuffixedVariant(
                wallHangingSign, "", ModelTemplates.WALL_HANGING_SIGN,
                ignored -> signTexture(hangingSign));

        blockModels.createRotatedVariantBlock(wallHangingSign, wallHangingSignModel);

        // Register standing sign blockstate
        blockModels.blockStateOutput.accept(
                BlockModelGenerators.createSign(
                        sign,
                        sign0, sign1, sign2, sign3));

        // Register hanging sign blockstate
        blockModels.blockStateOutput.accept(
                BlockModelGenerators.createHangingSign(
                        hangingSign,
                        hanging0, hanging1, hanging2, hanging3,
                        attached0, attached1, attached2, attached3));
    }
}