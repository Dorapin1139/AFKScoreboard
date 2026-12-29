package space.gorogoro.afkscoreboard;

import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.entity.EntityType;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;

final class CosmeticKinds {

    private CosmeticKinds() {
    }

    enum ParticleKind {
        SMOKE(Particle.CAMPFIRE_COSY_SMOKE),
        WHITE_SMOKE(Particle.WHITE_SMOKE),
        SPORE(Particle.SPORE_BLOSSOM_AIR),
        CRIMSON_SPORE(Particle.CRIMSON_SPORE),
        WARPED_SPORE(Particle.WARPED_SPORE),
        CHERRY(Particle.CHERRY_LEAVES),
        FIREFLY(Particle.FIREFLY),
        SNOW(Particle.SNOWFLAKE),
        ASH(Particle.ASH),
        WHITE_ASH(Particle.WHITE_ASH),
        MYCELIUM(Particle.MYCELIUM),
        SOUL(Particle.SOUL),
        PALE_OAK(Particle.PALE_OAK_LEAVES),
        FALLING_SPORE(Particle.FALLING_SPORE_BLOSSOM),
        SCULK_SOUL(Particle.SCULK_SOUL),
        DRIP(Particle.DRIPPING_DRIPSTONE_WATER),
        COMPOST(Particle.COMPOSTER),
        SIGNAL_SMOKE(Particle.CAMPFIRE_SIGNAL_SMOKE);

        final Particle particle;

        ParticleKind(Particle particle) {
            this.particle = particle;
        }

        static ParticleKind parse(String raw) {
            if (raw == null || raw.isBlank()) {
                return null;
            }
            try {
                return ParticleKind.valueOf(raw.trim().toUpperCase(Locale.ROOT));
            } catch (IllegalArgumentException ignored) {
                return null;
            }
        }

        static ParticleKind random() {
            ParticleKind[] values = values();
            return values[ThreadLocalRandom.current().nextInt(values.length)];
        }
    }

    enum BlockKind {
        COBWEB(Material.COBWEB),
        AZALEA(Material.FLOWERING_AZALEA_LEAVES),
        PETALS(Material.PINK_PETALS),
        MOSS(Material.MOSS_CARPET),
        MOSS_BLOCK(Material.MOSS_BLOCK),
        VINE(Material.VINE),
        BROWN_MUSHROOM(Material.BROWN_MUSHROOM),
        RED_MUSHROOM(Material.RED_MUSHROOM),
        DEAD_BUSH(Material.DEAD_BUSH),
        PALE_HANGING_MOSS(Material.PALE_HANGING_MOSS),
        PALE_OAK_LEAVES(Material.PALE_OAK_LEAVES),
        AZALEA_LEAVES(Material.AZALEA_LEAVES),
        HANGING_ROOTS(Material.HANGING_ROOTS),
        GLOW_LICHEN(Material.GLOW_LICHEN),
        SPORE_BLOSSOM(Material.SPORE_BLOSSOM),
        PALE_MOSS(Material.PALE_MOSS_CARPET),
        PALE_MOSS_BLOCK(Material.PALE_MOSS_BLOCK),
        EYEBLOSSOM(Material.CLOSED_EYEBLOSSOM),
        SHORT_GRASS(Material.SHORT_GRASS),
        FERN(Material.FERN),
        DRY_GRASS(Material.SHORT_DRY_GRASS),
        BUSH(Material.BUSH),
        FIREFLY_BUSH(Material.FIREFLY_BUSH),
        CAVE_VINES(Material.CAVE_VINES),
        LARGE_FERN(Material.LARGE_FERN),
        TALL_DRY_GRASS(Material.TALL_DRY_GRASS),
        OPEN_EYEBLOSSOM(Material.OPEN_EYEBLOSSOM),
        SEAGRASS(Material.SEAGRASS),
        KELP(Material.KELP),
        MANGROVE_ROOTS(Material.MANGROVE_ROOTS),
        MANGROVE_PROPAGULE(Material.MANGROVE_PROPAGULE),
        SMALL_DRIPLEAF(Material.SMALL_DRIPLEAF),
        SCULK_VEIN(Material.SCULK_VEIN),
        RESIN_CLUMP(Material.RESIN_CLUMP),
        AZALEA_BUSH(Material.AZALEA),
        CAVE_VINES_BERRIES(Material.CAVE_VINES),
        TWISTING_VINES(Material.TWISTING_VINES),
        WEEPING_VINES(Material.WEEPING_VINES),
        CRIMSON_ROOTS(Material.CRIMSON_ROOTS),
        WARPED_ROOTS(Material.WARPED_ROOTS),
        NETHER_SPROUTS(Material.NETHER_SPROUTS),
        CRIMSON_FUNGUS(Material.CRIMSON_FUNGUS),
        WARPED_FUNGUS(Material.WARPED_FUNGUS);

        final Material material;

        BlockKind(Material material) {
            this.material = material;
        }

        static BlockKind parse(String raw) {
            if (raw == null || raw.isBlank()) {
                return null;
            }
            try {
                return BlockKind.valueOf(raw.trim().toUpperCase(Locale.ROOT));
            } catch (IllegalArgumentException ignored) {
                return null;
            }
        }

        static BlockKind random() {
            BlockKind[] values = values();
            return values[ThreadLocalRandom.current().nextInt(values.length)];
        }
    }

    enum MountKind {
        CAT(EntityType.CAT),
        FROG(EntityType.FROG),
        PUFFERFISH(EntityType.PUFFERFISH),
        PUFFERFISH_HALF(EntityType.PUFFERFISH),
        CHICKEN(EntityType.CHICKEN),
        RABBIT(EntityType.RABBIT),
        FOX(EntityType.FOX),
        BEE(EntityType.BEE),
        PARROT(EntityType.PARROT),
        COW(EntityType.COW),
        POLAR_BEAR(EntityType.POLAR_BEAR),
        VILLAGER(EntityType.VILLAGER),
        WOLF(EntityType.WOLF),
        TURTLE(EntityType.TURTLE),
        AXOLOTL(EntityType.AXOLOTL),
        COD(EntityType.COD),
        SALMON(EntityType.SALMON),
        MOOSHROOM(EntityType.MOOSHROOM),
        SQUID(EntityType.SQUID),
        GLOW_SQUID(EntityType.GLOW_SQUID),
        ARMADILLO(EntityType.ARMADILLO),
        NAUTILUS(EntityType.NAUTILUS),
        ZOMBIE_NAUTILUS(EntityType.ZOMBIE_NAUTILUS),
        SNIFFER(EntityType.SNIFFER),
        CAMEL(EntityType.CAMEL),
        GOAT(EntityType.GOAT),
        PIG(EntityType.PIG),
        SHEEP(EntityType.SHEEP),
        PANDA(EntityType.PANDA),
        SLIME(EntityType.SLIME),
        ALLAY(EntityType.ALLAY),
        BAT(EntityType.BAT),
        OCELOT(EntityType.OCELOT),
        // 大人のオウムガイとは別枠。大きさは子供のまま
        NAUTILUS_BABY(EntityType.NAUTILUS),
        CAMEL_HUSK(EntityType.CAMEL_HUSK),
        SNOW_GOLEM(EntityType.SNOW_GOLEM),
        // カボチャを外した雪ゴーレム。setDerp
        SNOW_GOLEM_BARE(EntityType.SNOW_GOLEM),
        IRON_GOLEM(EntityType.IRON_GOLEM),
        DOLPHIN(EntityType.DOLPHIN),
        // 敵。音も攻撃も出さない。大きさは mountedScale
        GHAST(EntityType.GHAST),
        CREAKING(EntityType.CREAKING),
        WARDEN(EntityType.WARDEN),
        MAGMA_CUBE(EntityType.MAGMA_CUBE),
        PIGLIN(EntityType.PIGLIN),
        // 子供枠の大人。子供の抽選名はそのまま。オウムガイの大人は NAUTILUS
        FOX_ADULT(EntityType.FOX),
        COW_ADULT(EntityType.COW),
        MOOSHROOM_ADULT(EntityType.MOOSHROOM),
        PIG_ADULT(EntityType.PIG),
        SHEEP_ADULT(EntityType.SHEEP),
        VEX(EntityType.VEX),
        GUARDIAN(EntityType.GUARDIAN),
        ELDER_GUARDIAN(EntityType.ELDER_GUARDIAN),
        RAVAGER(EntityType.RAVAGER),
        // レア枠。random() で合わせて 1％。中身は均等
        CREEPER(EntityType.CREEPER),
        CHARGED_CREEPER(EntityType.CREEPER);

        final EntityType entityType;

        MountKind(EntityType entityType) {
            this.entityType = entityType;
        }

        boolean baby() {
            return this == FOX || this == COW || this == POLAR_BEAR || this == VILLAGER
                    || this == MOOSHROOM || this == GOAT || this == PIG || this == SHEEP
                    || this == NAUTILUS_BABY
                    || this == PIGLIN;
        }

        boolean rare() {
            return this == CREEPER || this == CHARGED_CREEPER
                    || this == GHAST || this == CREAKING || this == WARDEN || this == ELDER_GUARDIAN;
        }

        /** 頭に乗せたとき大きすぎるものだけ、バニラの scale 属性で縮める。1.0 はそのまま。 */
        double mountedScale() {
            return switch (this) {
                case SNIFFER, CAMEL, CAMEL_HUSK -> 0.35;
                // 一辺 4 を、頭に乗るくらい（約 0.64）まで
                case GHAST -> 0.16;
                // 身長 2.9 を、約 0.73 まで
                case WARDEN -> 0.25;
                case CREAKING, RAVAGER -> 0.28;
                // 一辺 2 を、約 0.64 まで
                case ELDER_GUARDIAN -> 0.32;
                // 身長 2.7・幅 1.4 を、頭に乗るくらいまで
                case IRON_GOLEM -> 0.3;
                // 身長 1.9 を、約 0.76 まで。カボチャの有無は別枠
                case SNOW_GOLEM, SNOW_GOLEM_BARE -> 0.4;
                // 体が長いので、頭の幅くらいまで
                case DOLPHIN -> 0.5;
                // 牛・ムーシュルームは高さ 1.4、羊は 1.3 を約 0.65 まで
                case COW_ADULT, MOOSHROOM_ADULT, SHEEP_ADULT -> 0.5;
                // 身長 1.7 を、頭より少し大きいくらい（約 0.85）まで。爆発は別で止める
                case CREEPER, CHARGED_CREEPER -> 0.5;
                case PANDA -> 0.45;
                // 甲羅の幅 1.2 を、頭の幅くらい（約 0.6）まで
                case TURTLE -> 0.5;
                case SLIME, MAGMA_CUBE -> 0.55;
                case GUARDIAN -> 0.65;
                // 子供の身長 1 前後を約 0.7 まで。大人の豚は 0.9 を約 0.63 まで
                case PIGLIN, PIG_ADULT -> 0.7;
                // 大人の狐。高さ 0.7 を約 0.6 まで
                case FOX_ADULT -> 0.85;
                // 高さ 0.95・幅 0.875 を、約 0.6 まで。子供のオウムガイは縮めない
                case NAUTILUS, ZOMBIE_NAUTILUS -> 0.65;
                // 当たり 0.8 に触手が足るので、胴が頭に収まるくらい
                case SQUID, GLOW_SQUID -> 0.7;
                // 座っても胴が長い。高さ 0.85 を約 0.64 まで
                case WOLF -> 0.75;
                // 最大膨張はトゲ込みで頭より大きいので少しだけ縮める。半膨張は 1.0
                case PUFFERFISH -> 0.8;
                case VEX -> 0.9;
                default -> 1.0;
            };
        }

        static MountKind parse(String raw) {
            if (raw == null || raw.isBlank()) {
                return null;
            }
            try {
                return MountKind.valueOf(raw.trim().toUpperCase(Locale.ROOT));
            } catch (IllegalArgumentException ignored) {
                return null;
            }
        }

        static MountKind random() {
            ThreadLocalRandom random = ThreadLocalRandom.current();
            // クリーパー、帯電、ガスト、クリーキング、ウォーデン、エルダーガーディアンは合わせて 1％。その中は均等
            if (random.nextInt(100) == 0) {
                List<MountKind> rare = new ArrayList<>();
                for (MountKind kind : values()) {
                    if (kind.rare()) {
                        rare.add(kind);
                    }
                }
                return rare.get(random.nextInt(rare.size()));
            }
            List<MountKind> pool = new ArrayList<>();
            for (MountKind kind : values()) {
                if (!kind.rare()) {
                    pool.add(kind);
                }
            }
            return pool.get(random.nextInt(pool.size()));
        }
    }
}
