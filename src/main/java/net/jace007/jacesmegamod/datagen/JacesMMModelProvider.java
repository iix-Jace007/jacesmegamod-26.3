package net.jace007.jacesmegamod.datagen;

import net.jace007.jacesmegamod.JacesMegaMod;
import net.jace007.jacesmegamod.block.JacesMMBlocks;
import net.jace007.jacesmegamod.datagen.custom.JacesMMSignModelGenerator;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;

public class JacesMMModelProvider extends ModelProvider {
    public JacesMMModelProvider(PackOutput output) {
        super(output, JacesMegaMod.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {

        //* ITEMS *//

        //itemModels.generateFlatItem(JaceMMItems.GOTHITE_INGOT.get(), ModelTemplates.FLAT_ITEM);
        //itemModels.generateFlatItem(JaceMMItems.BALLOONITE.get(), ModelTemplates.FLAT_ITEM);

        //* BLOCKS *//

        //blockModels.createTrivialCube(JacesMMBlocks.BALLOONITE_BLOCK.get());
        //blockModels.createTrivialCube(JacesMMBlocks.BALLOONITE_ORE.get());

        // A-Town Trumphwood
        blockModels.createTintedLeaves(
                JacesMMBlocks.ATOWN_TRUMPHWOOD_LEAVES.get(), TexturedModel.LEAVES, -1);
        blockModels.createPlantWithDefaultItem(
                JacesMMBlocks.ATOWN_TRUMPHWOOD_SAPLING.get(), JacesMMBlocks.POTTED_ATOWN_TRUMPHWOOD_SAPLING.get(),
                BlockModelGenerators.PlantType.NOT_TINTED);
        itemModels.generateFlatItem(
                JacesMMBlocks.ATOWN_TRUMPHWOOD_HANGING_SIGN.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(
                JacesMMBlocks.ATOWN_TRUMPHWOOD_SIGN.get().asItem(), ModelTemplates.FLAT_ITEM);
        blockModels.woodProvider(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG.get())
                .logWithHorizontal(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG.get())
                .wood(JacesMMBlocks.ATOWN_TRUMPHWOOD_WOOD.get());
        blockModels.woodProvider(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG.get())
                .logWithHorizontal(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG.get())
                .wood(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_WOOD.get());
        blockModels.familyWithExistingFullBlock(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG.get())
                .stairs(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_STAIRS.get())
                .slab(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_SLAB.get())
                .fence(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_FENCE.get())
                .fenceGate(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_FENCE_GATE.get())
                .trapdoor(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_TRAPDOOR.get());
        blockModels.familyWithExistingFullBlock(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG.get())
                .stairs(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG_STAIRS.get())
                .slab(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG_SLAB.get());
        blockModels.family(JacesMMBlocks.ATOWN_TRUMPHWOOD_PLANKS.get())
                .stairs(JacesMMBlocks.ATOWN_TRUMPHWOOD_STAIRS.get())
                .slab(JacesMMBlocks.ATOWN_TRUMPHWOOD_SLAB.get())
                .pressurePlate(JacesMMBlocks.ATOWN_TRUMPHWOOD_PRESSUREPLATE.get())
                .button(JacesMMBlocks.ATOWN_TRUMPHWOOD_BUTTON.get())
                .fence(JacesMMBlocks.ATOWN_TRUMPHWOOD_FENCE.get())
                .fenceGate(JacesMMBlocks.ATOWN_TRUMPHWOOD_FENCE_GATE.get())
                .door(JacesMMBlocks.ATOWN_TRUMPHWOOD_DOOR.get())
                .trapdoor(JacesMMBlocks.ATOWN_TRUMPHWOOD_TRAPDOOR.get());

        // Aaron Mulberry
        blockModels.createTintedLeaves(
                JacesMMBlocks.AARON_MULBERRY_LEAVES.get(), TexturedModel.LEAVES, -1);
        blockModels.createPlantWithDefaultItem(
                JacesMMBlocks.AARON_MULBERRY_SAPLING.get(), JacesMMBlocks.POTTED_AARON_MULBERRY_SAPLING.get(),
                BlockModelGenerators.PlantType.NOT_TINTED);
        itemModels.generateFlatItem(
                JacesMMBlocks.AARON_MULBERRY_HANGING_SIGN.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(
                JacesMMBlocks.AARON_MULBERRY_SIGN.get().asItem(), ModelTemplates.FLAT_ITEM);
        blockModels.woodProvider(JacesMMBlocks.AARON_MULBERRY_LOG.get())
                .logWithHorizontal(JacesMMBlocks.AARON_MULBERRY_LOG.get())
                .wood(JacesMMBlocks.AARON_MULBERRY_WOOD.get());
        blockModels.woodProvider(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG.get())
                .logWithHorizontal(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG.get())
                .wood(JacesMMBlocks.STRIPPED_AARON_MULBERRY_WOOD.get());
        blockModels.familyWithExistingFullBlock(JacesMMBlocks.AARON_MULBERRY_LOG.get())
                .stairs(JacesMMBlocks.AARON_MULBERRY_LOG_STAIRS.get())
                .slab(JacesMMBlocks.AARON_MULBERRY_LOG_SLAB.get())
                .fence(JacesMMBlocks.AARON_MULBERRY_LOG_FENCE.get())
                .fenceGate(JacesMMBlocks.AARON_MULBERRY_LOG_FENCE_GATE.get())
                .trapdoor(JacesMMBlocks.AARON_MULBERRY_LOG_TRAPDOOR.get());
        blockModels.familyWithExistingFullBlock(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG.get())
                .stairs(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG_STAIRS.get())
                .slab(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG_SLAB.get());
        blockModels.family(JacesMMBlocks.AARON_MULBERRY_PLANKS.get())
                .stairs(JacesMMBlocks.AARON_MULBERRY_STAIRS.get())
                .slab(JacesMMBlocks.AARON_MULBERRY_SLAB.get())
                .pressurePlate(JacesMMBlocks.AARON_MULBERRY_PRESSUREPLATE.get())
                .button(JacesMMBlocks.AARON_MULBERRY_BUTTON.get())
                .fence(JacesMMBlocks.AARON_MULBERRY_FENCE.get())
                .fenceGate(JacesMMBlocks.AARON_MULBERRY_FENCE_GATE.get())
                .door(JacesMMBlocks.AARON_MULBERRY_DOOR.get())
                .trapdoor(JacesMMBlocks.AARON_MULBERRY_TRAPDOOR.get());

        // Abby Cherry
        blockModels.createTintedLeaves(
                JacesMMBlocks.ABBY_CHERRY_LEAVES.get(), TexturedModel.LEAVES, -1);
        blockModels.createPlantWithDefaultItem(
                JacesMMBlocks.ABBY_CHERRY_SAPLING.get(), JacesMMBlocks.POTTED_ABBY_CHERRY_SAPLING.get(),
                BlockModelGenerators.PlantType.NOT_TINTED);
        itemModels.generateFlatItem(
                JacesMMBlocks.ABBY_CHERRY_HANGING_SIGN.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(
                JacesMMBlocks.ABBY_CHERRY_SIGN.get().asItem(), ModelTemplates.FLAT_ITEM);
        blockModels.woodProvider(JacesMMBlocks.ABBY_CHERRY_LOG.get())
                .logWithHorizontal(JacesMMBlocks.ABBY_CHERRY_LOG.get())
                .wood(JacesMMBlocks.ABBY_CHERRY_WOOD.get());
        blockModels.woodProvider(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG.get())
                .logWithHorizontal(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG.get())
                .wood(JacesMMBlocks.STRIPPED_ABBY_CHERRY_WOOD.get());
        blockModels.familyWithExistingFullBlock(JacesMMBlocks.ABBY_CHERRY_LOG.get())
                .stairs(JacesMMBlocks.ABBY_CHERRY_LOG_STAIRS.get())
                .slab(JacesMMBlocks.ABBY_CHERRY_LOG_SLAB.get())
                .fence(JacesMMBlocks.ABBY_CHERRY_LOG_FENCE.get())
                .fenceGate(JacesMMBlocks.ABBY_CHERRY_LOG_FENCE_GATE.get())
                .trapdoor(JacesMMBlocks.ABBY_CHERRY_LOG_TRAPDOOR.get());
        blockModels.familyWithExistingFullBlock(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG.get())
                .stairs(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG_STAIRS.get())
                .slab(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG_SLAB.get());
        blockModels.family(JacesMMBlocks.ABBY_CHERRY_PLANKS.get())
                .stairs(JacesMMBlocks.ABBY_CHERRY_STAIRS.get())
                .slab(JacesMMBlocks.ABBY_CHERRY_SLAB.get())
                .pressurePlate(JacesMMBlocks.ABBY_CHERRY_PRESSUREPLATE.get())
                .button(JacesMMBlocks.ABBY_CHERRY_BUTTON.get())
                .fence(JacesMMBlocks.ABBY_CHERRY_FENCE.get())
                .fenceGate(JacesMMBlocks.ABBY_CHERRY_FENCE_GATE.get())
                .door(JacesMMBlocks.ABBY_CHERRY_DOOR.get())
                .trapdoor(JacesMMBlocks.ABBY_CHERRY_TRAPDOOR.get());

        // Agrabah Cedar
        blockModels.createTintedLeaves(
                JacesMMBlocks.AGRABAH_CEDAR_LEAVES.get(), TexturedModel.LEAVES, -1);
        blockModels.createPlantWithDefaultItem(
                JacesMMBlocks.AGRABAH_CEDAR_SAPLING.get(), JacesMMBlocks.POTTED_AGRABAH_CEDAR_SAPLING.get(),
                BlockModelGenerators.PlantType.NOT_TINTED);
        itemModels.generateFlatItem(
                JacesMMBlocks.AGRABAH_CEDAR_HANGING_SIGN.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(
                JacesMMBlocks.AGRABAH_CEDAR_SIGN.get().asItem(), ModelTemplates.FLAT_ITEM);
        blockModels.woodProvider(JacesMMBlocks.AGRABAH_CEDAR_LOG.get())
                .logWithHorizontal(JacesMMBlocks.AGRABAH_CEDAR_LOG.get())
                .wood(JacesMMBlocks.AGRABAH_CEDAR_WOOD.get());
        blockModels.woodProvider(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG.get())
                .logWithHorizontal(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG.get())
                .wood(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_WOOD.get());
        blockModels.familyWithExistingFullBlock(JacesMMBlocks.AGRABAH_CEDAR_LOG.get())
                .stairs(JacesMMBlocks.AGRABAH_CEDAR_LOG_STAIRS.get())
                .slab(JacesMMBlocks.AGRABAH_CEDAR_LOG_SLAB.get())
                .fence(JacesMMBlocks.AGRABAH_CEDAR_LOG_FENCE.get())
                .fenceGate(JacesMMBlocks.AGRABAH_CEDAR_LOG_FENCE_GATE.get())
                .trapdoor(JacesMMBlocks.AGRABAH_CEDAR_LOG_TRAPDOOR.get());
        blockModels.familyWithExistingFullBlock(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG.get())
                .stairs(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG_STAIRS.get())
                .slab(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG_SLAB.get());
        blockModels.family(JacesMMBlocks.AGRABAH_CEDAR_PLANKS.get())
                .stairs(JacesMMBlocks.AGRABAH_CEDAR_STAIRS.get())
                .slab(JacesMMBlocks.AGRABAH_CEDAR_SLAB.get())
                .pressurePlate(JacesMMBlocks.AGRABAH_CEDAR_PRESSUREPLATE.get())
                .button(JacesMMBlocks.AGRABAH_CEDAR_BUTTON.get())
                .fence(JacesMMBlocks.AGRABAH_CEDAR_FENCE.get())
                .fenceGate(JacesMMBlocks.AGRABAH_CEDAR_FENCE_GATE.get())
                .door(JacesMMBlocks.AGRABAH_CEDAR_DOOR.get())
                .trapdoor(JacesMMBlocks.AGRABAH_CEDAR_TRAPDOOR.get());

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

        /* signs */
        JacesMMSignModelGenerator.register(blockModels);
    }
}