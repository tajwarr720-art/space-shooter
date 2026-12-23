
import greenfoot.*;


// ==========================================
// REQUIREMENT: INHERITANCE
// UpgradeShop inherits from Greenfoot's World
// class to create the upgrade shop screen.
// ==========================================
public class UpgradeShop extends World
{
    // ==========================================
    // THE HANGAR
    // Permanent upgrades, weapons, and ship models.
    // ==========================================

    private int displayedCoins = -1;

    // Increased performance upgrade prices.
    private final int[] enginePrices =
        {300, 600, 1000, 1500, 2200};

    private final int[] fireRatePrices =
        {350, 750, 1200, 1800, 2500};

    private final int[] damagePrices =
        {400, 800, 1300, 2000, 2800};

    private final int[] laserVelocityPrices =
        {350, 750, 1200, 1800, 2500};

    private final int[] criticalStrikePrices =
        {500, 900, 1500, 2200, 3000};

    // Increased defense upgrade prices.
    private final int[] armorPrices =
        {350, 750, 1200};

    private final int[] shieldPrices =
        {500, 1000, 1600};

    // Prices use the original weapon IDs from UpgradeManager.
    // Standard Laser = 0, Dual Cannons = 1,
    // Triple Spread = 2, Rapid Pulse = 3,
    // Plasma Cannon = 4.
    private final int[] weaponPrices =
        {0, 3500, 5000, 7000, 2500};

    // Increased spaceship model prices.
    private final int markIIPrice = 2500;
    private final int markIIIPrice = 4500;
    private final int markIVPrice = 7000;
    private final int markVPrice = 10000;

    // 0 = Weapons, 1 = Performance,
    // 2 = Defense, 3 = Ship Models.
    private int selectedCategory = 0;

    private String message = "WELCOME TO THE HANGAR";

    public UpgradeShop()
    {
        super(960, 720, 1);

        CoinManager.loadCoins();
        UpgradeManager.loadUpgrades();

        refreshShop();
    }

    // ==========================================
    // REQUIREMENT: EVENT HANDLING
    // Detects mouse clicks and responds to user
    // interactions with the upgrade shop.
    // ==========================================
    public void act()
    {
        if (displayedCoins != CoinManager.getTotalCoins())
            refreshShop();

        if (Greenfoot.mouseClicked(null))
        {
            MouseInfo mouse = Greenfoot.getMouseInfo();

            if (mouse != null)
                handleClick(mouse.getX(), mouse.getY());
        }
    }

    // ==========================================
    // COMPLETE SHOP REDRAW
    // ==========================================
    private void refreshShop()
    {
        GreenfootImage bg = new GreenfootImage(960, 720);

        drawBackground(bg);
        drawHeader(bg);
        drawNavigation(bg);
        drawWallet(bg);

        if (selectedCategory == 0)
            drawWeaponsPage(bg);
        else if (selectedCategory == 1)
            drawPerformancePage(bg);
        else if (selectedCategory == 2)
            drawDefensePage(bg);
        else
            drawShipModelsPage(bg);

        drawFooter(bg);

        setBackground(bg);

        displayedCoins = CoinManager.getTotalCoins();
    }

    // ==========================================
    // BACKGROUND
    // ==========================================
    private void drawBackground(GreenfootImage bg)
    {
        bg.setColor(new Color(5, 10, 24));
        bg.fill();

        for (int i = 0; i < 100; i++)
        {
            int x = (i * 137 + 53) % 960;
            int y = (i * 89 + 31) % 720;

            bg.setColor(new Color(45, 75, 115));
            bg.fillOval(x, y, 2, 2);
        }

        bg.setColor(new Color(20, 45, 70));

        for (int y = 150; y < 650; y += 50)
            bg.drawLine(25, y, 935, y);

        bg.setColor(new Color(12, 22, 42));
        bg.fillRect(35, 175, 890, 455);

        bg.setColor(new Color(45, 95, 135));
        bg.drawRect(35, 175, 890, 455);
    }

    // ==========================================
    // HEADER
    // ==========================================
    private void drawHeader(GreenfootImage bg)
    {
        bg.setColor(new Color(255, 65, 85));
        bg.setFont(new Font("Arial", true, false, 38));
        bg.drawString("THE HANGAR", 355, 55);

        bg.setColor(new Color(130, 180, 215));
        bg.setFont(new Font("Arial", false, false, 15));
        bg.drawString(
            "ADVANCED SHIP SYSTEMS AND WEAPON TECHNOLOGY",
            285, 82
        );

        bg.setColor(new Color(50, 210, 255));
        bg.drawLine(280, 100, 680, 100);
    }

    // ==========================================
    // CATEGORY NAVIGATION
    // ==========================================
    private void drawNavigation(GreenfootImage bg)
    {
        String[] names =
        {
            "WEAPONS",
            "PERFORMANCE",
            "DEFENSE",
            "SHIP MODELS"
        };

        int[] positions = {40, 265, 490, 715};

        for (int i = 0; i < names.length; i++)
        {
            boolean selected = selectedCategory == i;

            Color fill = selected
                ? new Color(25, 100, 145)
                : new Color(18, 35, 58);

            Color outline = selected
                ? new Color(65, 220, 255)
                : new Color(55, 90, 125);

            drawButton(
                bg, positions[i], 120, 200, 42,
                names[i], fill, outline, 17
            );
        }
    }

    // ==========================================
    // WALLET
    // ==========================================
    private void drawWallet(GreenfootImage bg)
    {
        bg.setColor(new Color(18, 32, 55));
        bg.fillRect(755, 25, 175, 55);

        bg.setColor(new Color(255, 190, 65));
        bg.drawRect(755, 25, 175, 55);

        bg.setColor(new Color(255, 205, 90));
        bg.setFont(new Font("Arial", true, false, 19));

        bg.drawString(
            "COINS: " + CoinManager.getTotalCoins(),
            770, 59
        );
    }

    // ==========================================
    // WEAPONS PAGE
    // Display order is separate from weapon IDs.
    // This preserves existing unlocks and equipment.
    // ==========================================
    private void drawWeaponsPage(GreenfootImage bg)
    {
        drawPageTitle(bg, "WEAPON SYSTEMS");

        int[] weaponOrder =
        {
            UpgradeManager.STANDARD_LASER,
            UpgradeManager.PLASMA_CANNON,
            UpgradeManager.DUAL_CANNONS,
            UpgradeManager.TRIPLE_SPREAD,
            UpgradeManager.RAPID_PULSE
        };

        String[] names =
        {
            "Standard Laser",
            "Plasma Cannon",
            "Dual Cannons",
            "Triple Spread",
            "Rapid Pulse"
        };

        String[] descriptions =
        {
            "One accurate straight projectile",
            "Heavy projectile with increased damage",
            "Two parallel laser projectiles",
            "Three projectiles in a spread",
            "Fast-firing energy projectiles"
        };

        for (int i = 0; i < weaponOrder.length; i++)
        {
            int weapon = weaponOrder[i];
            int y = 235 + (i * 75);

            drawRowPanel(bg, 65, y, 830, 65);

            bg.setColor(Color.WHITE);
            bg.setFont(new Font("Arial", true, false, 19));
            bg.drawString(names[i], 90, y + 26);

            bg.setColor(new Color(150, 180, 210));
            bg.setFont(new Font("Arial", false, false, 14));
            bg.drawString(descriptions[i], 90, y + 49);

            if (UpgradeManager.isWeaponUnlocked(weapon))
            {
                if (UpgradeManager.getEquippedWeapon() == weapon)
                {
                    drawButton(
                        bg, 710, y + 10, 165, 44,
                        "EQUIPPED",
                        new Color(25, 105, 75),
                        new Color(75, 235, 150), 16
                    );
                }
                else
                {
                    drawButton(
                        bg, 710, y + 10, 165, 44,
                        "EQUIP",
                        new Color(25, 75, 115),
                        new Color(70, 190, 255), 16
                    );
                }
            }
            else
            {
                drawButton(
                    bg, 710, y + 10, 165, 44,
                    "BUY " + weaponPrices[weapon],
                    new Color(105, 55, 25),
                    new Color(255, 180, 65), 16
                );
            }
        }
    }

    // ==========================================
    // PERFORMANCE PAGE
    // ==========================================
    private void drawPerformancePage(GreenfootImage bg)
    {
        drawPageTitle(bg, "PERFORMANCE SYSTEMS");

        drawCompactUpgradeRow(
            bg, 235, "ENGINE BOOST",
            "Increases spaceship movement speed",
            UpgradeManager.getEngineLevel(), enginePrices
        );

        drawCompactUpgradeRow(
            bg, 312, "FIRE RATE",
            "Reduces the delay between shots",
            UpgradeManager.getFireRateLevel(), fireRatePrices
        );

        drawCompactUpgradeRow(
            bg, 389, "WEAPON DAMAGE",
            "Increases damage dealt by projectiles",
            UpgradeManager.getDamageLevel(), damagePrices
        );

        drawCompactUpgradeRow(
            bg, 466, "LASER VELOCITY",
            "Increases the speed of laser projectiles",
            UpgradeManager.getLaserVelocityLevel(),
            laserVelocityPrices
        );

        drawCompactUpgradeRow(
            bg, 543, "CRITICAL STRIKE",
            "Chance to deal double damage with a laser",
            UpgradeManager.getCriticalStrikeLevel(),
            criticalStrikePrices
        );
    }

    // ==========================================
    // DEFENSE PAGE
    // ==========================================
    private void drawDefensePage(GreenfootImage bg)
    {
        drawPageTitle(bg, "DEFENSIVE SYSTEMS");

        drawUpgradeRow(
            bg, 265, "HULL REINFORCEMENT",
            "Increases maximum spaceship health",
            UpgradeManager.getArmorLevel(), armorPrices
        );

        drawUpgradeRow(
            bg, 405, "ENERGY SHIELD",
            "Automatically absorbs a hit when ready",
            UpgradeManager.getShieldLevel(), shieldPrices
        );
    }

    // ==========================================
    // COMPACT PERFORMANCE UPGRADE ROW
    // ==========================================
    private void drawCompactUpgradeRow(
        GreenfootImage bg, int y,
        String name, String description,
        int level, int[] prices)
    {
        drawRowPanel(bg, 65, y, 830, 68);

        bg.setColor(new Color(75, 215, 255));
        bg.setFont(new Font("Arial", true, false, 18));
        bg.drawString(name, 85, y + 25);

        bg.setColor(new Color(175, 195, 220));
        bg.setFont(new Font("Arial", false, false, 13));
        bg.drawString(description, 85, y + 49);

        bg.setColor(Color.WHITE);
        bg.setFont(new Font("Arial", true, false, 15));
        bg.drawString("LEVEL " + level + " / 5", 510, y + 39);

        if (level < 5)
        {
            bg.setColor(new Color(255, 200, 85));
            bg.setFont(new Font("Arial", false, false, 15));
            bg.drawString("COST: " + prices[level], 620, y + 39);

            drawButton(
                bg, 755, y + 12, 120, 44,
                "UPGRADE",
                new Color(115, 35, 55),
                new Color(255, 80, 105), 14
            );
        }
        else
        {
            bg.setColor(new Color(85, 235, 150));
            bg.setFont(new Font("Arial", true, false, 15));
            bg.drawString("MAX LEVEL", 755, y + 39);
        }
    }

    // ==========================================
    // STANDARD DEFENSE UPGRADE ROW
    // ==========================================
    private void drawUpgradeRow(
        GreenfootImage bg, int y,
        String name, String description,
        int level, int[] prices)
    {
        drawRowPanel(bg, 65, y, 830, 90);

        bg.setColor(new Color(75, 215, 255));
        bg.setFont(new Font("Arial", true, false, 21));
        bg.drawString(name, 95, y + 30);

        bg.setColor(new Color(175, 195, 220));
        bg.setFont(new Font("Arial", false, false, 15));
        bg.drawString(description, 95, y + 57);

        bg.setColor(Color.WHITE);
        bg.setFont(new Font("Arial", true, false, 17));
        bg.drawString("LEVEL " + level + " / 3", 480, y + 48);

        if (level < 3)
        {
            bg.setColor(new Color(255, 200, 85));
            bg.setFont(new Font("Arial", false, false, 16));
            bg.drawString("COST: " + prices[level], 590, y + 49);

            drawButton(
                bg, 735, y + 22, 135, 46,
                "UPGRADE",
                new Color(115, 35, 55),
                new Color(255, 80, 105), 16
            );
        }
        else
        {
            bg.setColor(new Color(85, 235, 150));
            bg.setFont(new Font("Arial", true, false, 17));
            bg.drawString("MAX LEVEL", 750, y + 49);
        }
    }

    // ==========================================
    // FIVE SPACESHIP MODELS
    // ==========================================
    private void drawShipModelsPage(GreenfootImage bg)
    {
        drawPageTitle(bg, "SPACESHIP HANGAR");

        drawShipRow(bg, 235, 1,
            "MARK I - INTERCEPTOR",
            "Sleek fighter jet | Red and silver");

        drawShipRow(bg, 310, 2,
            "MARK II - SHUTTLE",
            "Wide shuttle design | White and blue");

        drawShipRow(bg, 385, 3,
            "MARK III - HEAVY ASSAULT",
            "Armored attack craft | Gray and orange");

        drawShipRow(bg, 460, 4,
            "MARK IV - PHANTOM",
            "Angular stealth fighter | Black and purple");

        drawShipRow(bg, 535, 5,
            "MARK V - NOVA",
            "Advanced starfighter | Gold and cyan");
    }

    // ==========================================
    // INDIVIDUAL SHIP ROW
    // ==========================================
    private void drawShipRow(
        GreenfootImage bg, int y, int model,
        String name, String description)
    {
        drawRowPanel(bg, 65, y, 830, 65);

        bg.setColor(new Color(75, 215, 255));
        bg.setFont(new Font("Arial", true, false, 17));
        bg.drawString(name, 85, y + 25);

        bg.setColor(new Color(175, 195, 220));
        bg.setFont(new Font("Arial", false, false, 13));
        bg.drawString(description, 85, y + 48);

        drawShipPreview(bg, model, 635, y + 32);

        boolean unlocked = UpgradeManager.isShipUnlocked(model);
        boolean equipped = UpgradeManager.getEquippedShip() == model;

        if (equipped)
        {
            drawButton(
                bg, 710, y + 10, 165, 44,
                "EQUIPPED",
                new Color(25, 105, 75),
                new Color(75, 235, 150), 16
            );
        }
        else if (unlocked)
        {
            drawButton(
                bg, 710, y + 10, 165, 44,
                "EQUIP",
                new Color(25, 75, 115),
                new Color(70, 190, 255), 16
            );
        }
        else
        {
            int price = getShipPrice(model);

            drawButton(
                bg, 710, y + 10, 165, 44,
                "BUY " + price,
                new Color(105, 55, 25),
                new Color(255, 180, 65), 16
            );
        }
    }

    // ==========================================
    // SHIP PREVIEWS
    // Five different silhouettes and colors.
    // ==========================================
    private void drawShipPreview(
        GreenfootImage bg, int model, int cx, int cy)
    {
        Color main;
        Color accent;

        if (model == 1)
        {
            main = new Color(210, 65, 75);
            accent = new Color(220, 220, 230);

            fillShape(bg,
                new int[]{cx, cx + 12, cx + 33, cx + 20,
                          cx + 9, cx + 6, cx - 6, cx - 9,
                          cx - 20, cx - 33, cx - 12},
                new int[]{cy - 27, cy - 5, cy + 12, cy + 9,
                          cy + 24, cy + 14, cy + 14, cy + 24,
                          cy + 9, cy + 12, cy - 5},
                main);

            bg.setColor(accent);
            bg.fillOval(cx - 4, cy - 12, 8, 19);
        }
        else if (model == 2)
        {
            main = new Color(220, 230, 240);
            accent = new Color(55, 155, 245);

            fillShape(bg,
                new int[]{cx - 10, cx - 37, cx - 31, cx - 12,
                          cx + 12, cx + 31, cx + 37, cx + 10},
                new int[]{cy - 19, cy + 9, cy + 20, cy + 13,
                          cy + 13, cy + 20, cy + 9, cy - 19},
                main);

            bg.setColor(accent);
            bg.fillRect(cx - 5, cy - 20, 10, 37);
            bg.fillOval(cx - 4, cy - 12, 8, 13);
        }
        else if (model == 3)
        {
            main = new Color(100, 110, 125);
            accent = new Color(255, 135, 45);

            fillShape(bg,
                new int[]{cx - 11, cx - 40, cx - 35, cx - 19,
                          cx - 19, cx + 19, cx + 19, cx + 35,
                          cx + 40, cx + 11},
                new int[]{cy - 17, cy - 3, cy + 18, cy + 12,
                          cy + 20, cy + 20, cy + 12, cy + 18,
                          cy - 3, cy - 17},
                main);

            bg.setColor(accent);
            bg.fillRect(cx - 5, cy - 13, 10, 30);
            bg.fillRect(cx - 30, cy + 5, 9, 8);
            bg.fillRect(cx + 21, cy + 5, 9, 8);
        }
        else if (model == 4)
        {
            main = new Color(45, 35, 65);
            accent = new Color(180, 80, 255);

            fillShape(bg,
                new int[]{cx, cx + 10, cx + 42, cx + 22,
                          cx + 12, cx + 7, cx - 7, cx - 12,
                          cx - 22, cx - 42, cx - 10},
                new int[]{cy - 27, cy - 4, cy + 18, cy + 11,
                          cy + 22, cy + 9, cy + 9, cy + 22,
                          cy + 11, cy + 18, cy - 4},
                main);

            bg.setColor(accent);
            bg.fillOval(cx - 4, cy - 10, 8, 21);
        }
        else
        {
            main = new Color(205, 165, 55);
            accent = new Color(50, 230, 230);

            fillShape(bg,
                new int[]{cx, cx + 9, cx + 17, cx + 42,
                          cx + 34, cx + 12, cx + 9, cx - 9,
                          cx - 12, cx - 34, cx - 42,
                          cx - 17, cx - 9},
                new int[]{cy - 28, cy - 12, cy - 4, cy + 15,
                          cy + 21, cy + 11, cy + 23, cy + 23,
                          cy + 11, cy + 21, cy + 15,
                          cy - 4, cy - 12},
                main);

            bg.setColor(accent);
            bg.fillOval(cx - 4, cy - 14, 8, 18);
            bg.fillRect(cx - 25, cy + 12, 7, 6);
            bg.fillRect(cx + 18, cy + 12, 7, 6);
        }
    }

    private void fillShape(
        GreenfootImage bg, int[] x, int[] y, Color color)
    {
        bg.setColor(color);
        bg.fillPolygon(x, y, x.length);
    }

    private int getShipPrice(int model)
    {
        if (model == 2) return markIIPrice;
        if (model == 3) return markIIIPrice;
        if (model == 4) return markIVPrice;
        if (model == 5) return markVPrice;

        return 0;
    }

    // ==========================================
    // COMMON DRAWING METHODS
    // ==========================================
    private void drawPageTitle(
        GreenfootImage bg, String title)
    {
        bg.setColor(new Color(75, 215, 255));
        bg.setFont(new Font("Arial", true, false, 23));
        bg.drawString(title, 70, 215);
    }

    private void drawRowPanel(
        GreenfootImage bg,
        int x, int y, int width, int height)
    {
        bg.setColor(new Color(17, 32, 54));
        bg.fillRect(x, y, width, height);

        bg.setColor(new Color(45, 85, 120));
        bg.drawRect(x, y, width, height);
    }

    private void drawButton(
        GreenfootImage bg,
        int x, int y, int width, int height,
        String label, Color fill, Color outline,
        int fontSize)
    {
        bg.setColor(fill);
        bg.fillRect(x, y, width, height);

        bg.setColor(outline);
        bg.drawRect(x, y, width, height);

        bg.setColor(Color.WHITE);
        bg.setFont(new Font("Arial", true, false, fontSize));

        int textWidth = label.length() * fontSize / 2;
        int textX = x + (width - textWidth) / 2;

        bg.drawString(
            label, textX,
            y + (height + fontSize) / 2 - 3
        );
    }

    // ==========================================
    // FOOTER
    // ==========================================
    private void drawFooter(GreenfootImage bg)
    {
        drawButton(
            bg, 40, 660, 175, 42,
            "BACK TO MENU",
            new Color(35, 45, 65),
            new Color(255, 70, 85), 16
        );

        bg.setColor(new Color(130, 225, 255));
        bg.setFont(new Font("Arial", true, false, 17));
        bg.drawString(message, 275, 687);
    }

    // ==========================================
    // REQUIREMENT: EVENT HANDLING
    // Processes mouse coordinates to determine
    // which shop button or category was selected.
    // ==========================================
    private void handleClick(int x, int y)
    {
        // Back to Main Menu.
        if (x >= 40 && x <= 215 &&
            y >= 660 && y <= 702)
        {
            Greenfoot.playSound("button.mp3");
            Greenfoot.setWorld(new MainMenu());
            return;
        }

        // Category navigation.
        if (y >= 120 && y <= 162)
        {
            if (x >= 40 && x <= 240)
                selectedCategory = 0;
            else if (x >= 265 && x <= 465)
                selectedCategory = 1;
            else if (x >= 490 && x <= 690)
                selectedCategory = 2;
            else if (x >= 715 && x <= 915)
                selectedCategory = 3;
            else
                return;

            Greenfoot.playSound("button.mp3");

            message = "CATEGORY SELECTED";
            refreshShop();
            return;
        }

        // Weapon buttons.
        if (selectedCategory == 0)
        {
            for (int i = 0; i < 5; i++)
            {
                int rowY = 235 + (i * 75);

                if (x >= 710 && x <= 875 &&
                    y >= rowY + 10 && y <= rowY + 54)
                {
                    Greenfoot.playSound("button.mp3");
                    handleWeaponClick(x, y);
                    return;
                }
            }
        }

        // Performance upgrade buttons.
        else if (selectedCategory == 1)
        {
            if (x >= 755 && x <= 875 &&
                ((y >= 247 && y <= 291) ||
                 (y >= 324 && y <= 368) ||
                 (y >= 401 && y <= 445) ||
                 (y >= 478 && y <= 522) ||
                 (y >= 555 && y <= 599)))
            {
                Greenfoot.playSound("button.mp3");
                handlePerformanceClick(x, y);
                return;
            }
        }

        // Defense upgrade buttons.
        else if (selectedCategory == 2)
        {
            if (x >= 735 && x <= 870 &&
                ((y >= 287 && y <= 333) ||
                 (y >= 427 && y <= 473)))
            {
                Greenfoot.playSound("button.mp3");
                handleDefenseClick(x, y);
                return;
            }
        }

        // Ship model buttons.
        else if (selectedCategory == 3)
        {
            if (x >= 710 && x <= 875 &&
                ((y >= 245 && y <= 289) ||
                 (y >= 320 && y <= 364) ||
                 (y >= 395 && y <= 439) ||
                 (y >= 470 && y <= 514) ||
                 (y >= 545 && y <= 589)))
            {
                Greenfoot.playSound("button.mp3");
                handleShipClick(x, y);
                return;
            }
        }
    }

    // ==========================================
    // REQUIREMENT: EVENT HANDLING
    // Handles weapon purchases and equipment
    // based on the player's mouse selection.
    // ==========================================
    private void handleWeaponClick(int x, int y)
    {
        if (x < 710 || x > 875)
            return;

        // Convert displayed row into original weapon ID.
        int[] weaponOrder =
        {
            UpgradeManager.STANDARD_LASER,
            UpgradeManager.PLASMA_CANNON,
            UpgradeManager.DUAL_CANNONS,
            UpgradeManager.TRIPLE_SPREAD,
            UpgradeManager.RAPID_PULSE
        };

        int weapon = -1;

        for (int i = 0; i < weaponOrder.length; i++)
        {
            int rowY = 235 + (i * 75);

            if (y >= rowY + 10 && y <= rowY + 54)
            {
                weapon = weaponOrder[i];
                break;
            }
        }

        if (weapon < 0)
            return;

        if (UpgradeManager.isWeaponUnlocked(weapon))
        {
            if (UpgradeManager.equipWeapon(weapon))
                message = UpgradeManager.getWeaponName(weapon)
                    + " EQUIPPED";
        }
        else
        {
            try
            {
                CoinManager.spendCoins(weaponPrices[weapon]);
                UpgradeManager.unlockWeapon(weapon);
                UpgradeManager.equipWeapon(weapon);

                message = UpgradeManager.getWeaponName(weapon)
                    + " UNLOCKED AND EQUIPPED";
            }
            // ==========================================
            // REQUIREMENT: EXCEPTION HANDLING
            // Catches insufficient-credit errors when
            // the player attempts to buy a weapon.
            // ==========================================
            catch (InsufficientCreditsException e)
            {
                message = e.getMessage();
            }
        }

        refreshShop();
    }

    // ==========================================
    // PERFORMANCE UPGRADES
    // ==========================================
    private void handlePerformanceClick(int x, int y)
    {
        if (x < 755 || x > 875)
            return;

        if (y >= 247 && y <= 291)
            purchaseUpgrade(0);
        else if (y >= 324 && y <= 368)
            purchaseUpgrade(1);
        else if (y >= 401 && y <= 445)
            purchaseUpgrade(2);
        else if (y >= 478 && y <= 522)
            purchaseUpgrade(3);
        else if (y >= 555 && y <= 599)
            purchaseUpgrade(4);
    }

    // ==========================================
    // DEFENSE UPGRADES
    // ==========================================
    private void handleDefenseClick(int x, int y)
    {
        if (x < 735 || x > 870)
            return;

        if (y >= 287 && y <= 333)
            purchaseUpgrade(5);
        else if (y >= 427 && y <= 473)
            purchaseUpgrade(6);
    }

    // ==========================================
    // REQUIREMENT: EVENT HANDLING
    // Handles selection of the five spaceship
    // models in the hangar.
    // ==========================================
    private void handleShipClick(int x, int y)
    {
        if (x < 710 || x > 875)
            return;

        if (y >= 245 && y <= 289)
            handleShipModel(1);
        else if (y >= 320 && y <= 364)
            handleShipModel(2);
        else if (y >= 395 && y <= 439)
            handleShipModel(3);
        else if (y >= 470 && y <= 514)
            handleShipModel(4);
        else if (y >= 545 && y <= 589)
            handleShipModel(5);
    }

    // ==========================================
    // REQUIREMENT: EXCEPTION HANDLING
    // Handles insufficient-credit errors when
    // purchasing or unlocking a spaceship model.
    // ==========================================
    private void handleShipModel(int model)
    {
        if (UpgradeManager.isShipUnlocked(model))
        {
            UpgradeManager.equipShip(model);
            message = "MARK " + getRomanNumeral(model) + " EQUIPPED";
        }
        else
        {
            try
            {
                CoinManager.spendCoins(getShipPrice(model));

                UpgradeManager.unlockShip(model);
                UpgradeManager.equipShip(model);

                message = "MARK " + getRomanNumeral(model)
                    + " UNLOCKED AND EQUIPPED";
            }
            catch (InsufficientCreditsException e)
            {
                message = e.getMessage();
            }
        }

        refreshShop();
    }

    private String getRomanNumeral(int model)
    {
        if (model == 1) return "I";
        if (model == 2) return "II";
        if (model == 3) return "III";
        if (model == 4) return "IV";
        return "V";
    }

    // ==========================================
    // PERMANENT UPGRADE PURCHASES
    // 0 = Engine
    // 1 = Fire Rate
    // 2 = Weapon Damage
    // 3 = Laser Velocity
    // 4 = Critical Strike
    // 5 = Hull Reinforcement
    // 6 = Energy Shield
    // ==========================================
    // REQUIREMENT: EXCEPTION HANDLING
    // Handles insufficient-credit errors when
    // purchasing permanent player upgrades.
    // ==========================================
    private void purchaseUpgrade(int type)
    {
        int level;
        int price;
        boolean upgraded = false;

        int[] prices;

        if (type == 0)
        {
            level = UpgradeManager.getEngineLevel();
            prices = enginePrices;
        }
        else if (type == 1)
        {
            level = UpgradeManager.getFireRateLevel();
            prices = fireRatePrices;
        }
        else if (type == 2)
        {
            level = UpgradeManager.getDamageLevel();
            prices = damagePrices;
        }
        else if (type == 3)
        {
            level = UpgradeManager.getLaserVelocityLevel();
            prices = laserVelocityPrices;
        }
        else if (type == 4)
        {
            level = UpgradeManager.getCriticalStrikeLevel();
            prices = criticalStrikePrices;
        }
        else if (type == 5)
        {
            level = UpgradeManager.getArmorLevel();
            prices = armorPrices;
        }
        else
        {
            level = UpgradeManager.getShieldLevel();
            prices = shieldPrices;
        }

        int maximumLevel = (type <= 4) ? 5 : 3;

        if (level >= maximumLevel)
        {
            message = "UPGRADE ALREADY MAXED";
            refreshShop();
            return;
        }

        price = prices[level];

        try
        {
            CoinManager.spendCoins(price);

            if (type == 0)
                upgraded = UpgradeManager.upgradeEngine();
            else if (type == 1)
                upgraded = UpgradeManager.upgradeFireRate();
            else if (type == 2)
                upgraded = UpgradeManager.upgradeDamage();
            else if (type == 3)
                upgraded = UpgradeManager.upgradeLaserVelocity();
            else if (type == 4)
                upgraded = UpgradeManager.upgradeCriticalStrike();
            else if (type == 5)
                upgraded = UpgradeManager.upgradeArmor();
            else if (type == 6)
                upgraded = UpgradeManager.upgradeShield();

            if (upgraded)
                message = "UPGRADE PURCHASED SUCCESSFULLY";
            else
                message = "UPGRADE COULD NOT BE APPLIED";
        }
        // ==========================================
        // REQUIREMENT: EXCEPTION HANDLING
        // Catches insufficient-credit errors when
        // the player cannot afford an upgrade.
        // ==========================================
        catch (InsufficientCreditsException e)
        {
            message = e.getMessage();
        }

        refreshShop();
    }
}
