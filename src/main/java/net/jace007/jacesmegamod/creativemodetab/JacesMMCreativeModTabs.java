package net.jace007.jacesmegamod.creativemodetab;

import net.jace007.jacesmegamod.JacesMegaMod;
import net.jace007.jacesmegamod.block.JacesMMBlocks;
import net.jace007.jacesmegamod.item.JaceMMItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class JacesMMCreativeModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, JacesMegaMod.MOD_ID);

    public static final Supplier<CreativeModeTab> JMM_ORES_TAB = CREATIVE_MODE_TABS.register("jmm_ores_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(JacesMMBlocks.AARON_MULBERRY_LOG.get()))
                    .title(Component.translatable("creativetab.jacesmegamod.jmm_ores"))
                    .withTabsAfter(Identifier.fromNamespaceAndPath(JacesMegaMod.MOD_ID, "jmm_wood_tab"))
                    .displayItems((itemDisplayParameters, output) -> {
                        //output.accept(JaceMMItems.BALLOONITE);
                        //output.accept(JacesMMBlocks.BALLOONITE_BLOCK);
                        //output.accept(JacesMMBlocks.BALLOONITE_ORE);
                        //output.accept(JaceMMItems.GOTHITE_INGOT);


                    }).build());


    public static final Supplier<CreativeModeTab> JMM_WOOD_TAB = CREATIVE_MODE_TABS.register("jmm_wood_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(JacesMMBlocks.AARON_MULBERRY_LOG.get()))
                    .title(Component.translatable("creativetab.jacesmegamod.jmm_woods"))
                    .displayItems((itemDisplayParameters, output) -> {

                        // Atown Trumphwood
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_WOOD);
                        output.accept(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG);
                        output.accept(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_WOOD);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_PLANKS);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_STAIRS);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_STAIRS);
                        output.accept(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG_STAIRS);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_SLAB);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_SLAB);
                        output.accept(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG_SLAB);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_FENCE);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_FENCE);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_FENCE_GATE);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_FENCE_GATE);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_DOOR);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_TRAPDOOR);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_TRAPDOOR);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_PRESSUREPLATE);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_BUTTON);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_LEAVES);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_SAPLING);
                        output.accept(JaceMMItems.ATOWN_TRUMPHWOOD_SIGN);
                        output.accept(JaceMMItems.ATOWN_TRUMPHWOOD_HANGING_SIGN);
                        output.accept(JaceMMItems.ATOWN_TRUMPHWOOD_BOAT);
                        output.accept(JaceMMItems.ATOWN_TRUMPHWOOD_CHEST_BOAT);

                        // Aaron Mulberry
                        output.accept(JacesMMBlocks.AARON_MULBERRY_LOG);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_WOOD);
                        output.accept(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG);
                        output.accept(JacesMMBlocks.STRIPPED_AARON_MULBERRY_WOOD);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_PLANKS);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_STAIRS);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_LOG_STAIRS);
                        output.accept(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG_STAIRS);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_SLAB);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_LOG_SLAB);
                        output.accept(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG_SLAB);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_FENCE);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_LOG_FENCE);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_FENCE_GATE);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_LOG_FENCE_GATE);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_DOOR);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_TRAPDOOR);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_LOG_TRAPDOOR);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_PRESSUREPLATE);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_BUTTON);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_LEAVES);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_SAPLING);
                        output.accept(JaceMMItems.AARON_MULBERRY_SIGN);
                        output.accept(JaceMMItems.AARON_MULBERRY_HANGING_SIGN);
                        output.accept(JaceMMItems.AARON_MULBERRY_BOAT);
                        output.accept(JaceMMItems.AARON_MULBERRY_CHEST_BOAT);

                        // Abby Cherry
                        output.accept(JacesMMBlocks.ABBY_CHERRY_LOG);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_WOOD);
                        output.accept(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG);
                        output.accept(JacesMMBlocks.STRIPPED_ABBY_CHERRY_WOOD);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_PLANKS);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_STAIRS);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_LOG_STAIRS);
                        output.accept(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG_STAIRS);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_SLAB);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_LOG_SLAB);
                        output.accept(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG_SLAB);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_FENCE);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_LOG_FENCE);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_FENCE_GATE);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_LOG_FENCE_GATE);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_DOOR);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_TRAPDOOR);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_LOG_TRAPDOOR);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_PRESSUREPLATE);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_BUTTON);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_LEAVES);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_SAPLING);
                        output.accept(JaceMMItems.ABBY_CHERRY_SIGN);
                        output.accept(JaceMMItems.ABBY_CHERRY_HANGING_SIGN);
                        output.accept(JaceMMItems.ABBY_CHERRY_BOAT);
                        output.accept(JaceMMItems.ABBY_CHERRY_CHEST_BOAT);

                        // Abyssal Mangrove
                        output.accept(JacesMMBlocks.ABYSSAL_MANGROVE_LOG);
                        output.accept(JacesMMBlocks.ABYSSAL_MANGROVE_WOOD);
                        output.accept(JacesMMBlocks.STRIPPED_ABYSSAL_MANGROVE_LOG);
                        output.accept(JacesMMBlocks.STRIPPED_ABYSSAL_MANGROVE_WOOD);
                        output.accept(JacesMMBlocks.ABYSSAL_MANGROVE_PLANKS);
                        output.accept(JacesMMBlocks.ABYSSAL_MANGROVE_STAIRS);
                        output.accept(JacesMMBlocks.ABYSSAL_MANGROVE_LOG_STAIRS);
                        output.accept(JacesMMBlocks.STRIPPED_ABYSSAL_MANGROVE_LOG_STAIRS);
                        output.accept(JacesMMBlocks.ABYSSAL_MANGROVE_SLAB);
                        output.accept(JacesMMBlocks.ABYSSAL_MANGROVE_LOG_SLAB);
                        output.accept(JacesMMBlocks.STRIPPED_ABYSSAL_MANGROVE_LOG_SLAB);
                        output.accept(JacesMMBlocks.ABYSSAL_MANGROVE_FENCE);
                        output.accept(JacesMMBlocks.ABYSSAL_MANGROVE_LOG_FENCE);
                        output.accept(JacesMMBlocks.ABYSSAL_MANGROVE_FENCE_GATE);
                        output.accept(JacesMMBlocks.ABYSSAL_MANGROVE_LOG_FENCE_GATE);
                        output.accept(JacesMMBlocks.ABYSSAL_MANGROVE_DOOR);
                        output.accept(JacesMMBlocks.ABYSSAL_MANGROVE_TRAPDOOR);
                        output.accept(JacesMMBlocks.ABYSSAL_MANGROVE_LOG_TRAPDOOR);
                        output.accept(JacesMMBlocks.ABYSSAL_MANGROVE_PRESSUREPLATE);
                        output.accept(JacesMMBlocks.ABYSSAL_MANGROVE_BUTTON);
                        output.accept(JacesMMBlocks.ABYSSAL_MANGROVE_LEAVES);
                        output.accept(JacesMMBlocks.ABYSSAL_MANGROVE_SAPLING);
                        output.accept(JaceMMItems.ABYSSAL_MANGROVE_SIGN);
                        output.accept(JaceMMItems.ABYSSAL_MANGROVE_HANGING_SIGN);
                        output.accept(JaceMMItems.ABYSSAL_MANGROVE_BOAT);
                        output.accept(JaceMMItems.ABYSSAL_MANGROVE_CHEST_BOAT);

                        // Abysssmaw Deepwood
                        // Ace Blackwood
                        // Adrian Sycamore
                        // Aegiscrest Olivewood
                        // Aftonveil Ashwood
                        // Agatha Cypress

                        // Agrabah Cedar
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_LOG);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_WOOD);
                        output.accept(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG);
                        output.accept(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_WOOD);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_PLANKS);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_STAIRS);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_LOG_STAIRS);
                        output.accept(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG_STAIRS);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_SLAB);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_LOG_SLAB);
                        output.accept(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG_SLAB);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_FENCE);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_LOG_FENCE);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_FENCE_GATE);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_LOG_FENCE_GATE);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_DOOR);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_TRAPDOOR);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_LOG_TRAPDOOR);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_PRESSUREPLATE);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_BUTTON);
                        output.accept(JaceMMItems.AGRABAH_CEDAR_SIGN);
                        output.accept(JaceMMItems.AGRABAH_CEDAR_HANGING_SIGN);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_LEAVES);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_SAPLING);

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

                    }).build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
