# 🏰 Attack on Titans - Tower Defense Game

A Java-based tower defense strategy game inspired by the Attack on Titans universe. Defend humanity's last stronghold against the Titan invasion using strategic weapon placement and resource management.

## 🎮 Game Overview

**Attack on Titans** is a turn-based tower defense game where you must protect walls from approaching Titans by strategically purchasing and deploying weapons. The game features:

- **Two Difficulty Modes**: Easy (3 lanes, 250 resources/lane) and Hard (5 lanes, 125 resources/lane)
- **Multiple Titan Types**: Pure, Abnormal, Armored, and Colossal Titans with different abilities
- **Four Weapon Types**: Piercing Cannon, Sniper Cannon, Volley Spread Cannon, and Wall Trap
- **Strategic Gameplay**: Manage resources, choose weapon placement, and survive increasingly difficult waves

## 🚀 Features

### Game Modes
- **Easy Mode**: 3 defensive lanes, 250 resources per lane, gradual difficulty increase
- **Hard Mode**: 5 defensive lanes, 125 resources per lane, intense challenge for experienced players

### Titan Types
- **Pure Titan (P)**: Basic titan with moderate health and speed
- **Abnormal Titan (A)**: Faster and more dangerous than pure titans
- **Armored Titan (R)**: High health and damage resistance
- **Colossal Titan (C)**: Massive health pool and devastating attacks

### Weapon Arsenal
- **[P] Piercing Cannon**: Attacks up to 5 closest titans in the lane
- **[S] Sniper Cannon**: High-precision single target attacks
- **[V] Volley Spread Cannon**: Area attack within specific range
- **[T] Wall Trap**: Defensive trap for titans at the wall

### Game Phases
- **Early Phase** (Turns 1-14): Introduction to basic mechanics
- **Intense Phase** (Turns 15-29): Increased difficulty and titan spawns
- **Grumbling Phase** (Turns 30+): Maximum challenge with escalating titan waves

## 🛠️ Technical Requirements

### Prerequisites
- **Java 8** or higher (JavaFX included)
- **Eclipse IDE** (recommended) or any Java IDE
- **Git** for version control

### System Requirements
- **OS**: Windows, macOS, or Linux
- **RAM**: 2GB minimum, 4GB recommended
- **Storage**: 100MB free space
- **Display**: 1024x768 minimum resolution

## 📦 Installation & Setup

### Option 1: Using Eclipse IDE (Recommended)

1. **Clone the repository**
   ```bash
   git clone https://github.com/alihazzem/attack-on-titans-tower-defense.git
   cd attack-on-titans-tower-defense
   ```

2. **Import into Eclipse**
   - Open Eclipse IDE
   - Go to `File` → `Import` → `General` → `Existing Projects into Workspace`
   - Select the `attack-on-titans-tower-defense` folder
   - Click `Finish`

3. **Configure JavaFX** (if needed)
   - Right-click on the project → `Properties`
   - Go to `Java Build Path` → `Libraries`
   - Ensure JavaFX is properly configured for your Java version

4. **Run the game**
   - Right-click on `AttackOnTitansApplication.java`
   - Select `Run As` → `Java Application`

### Option 2: Command Line

1. **Navigate to the project directory**
   ```bash
   cd attack-on-titans-tower-defense
   ```

2. **Compile the project**
   ```bash
   javac -cp "src" src/game/gui/AttackOnTitansApplication.java
   ```

3. **Run the game**
   ```bash
   java -cp "src" game.gui.AttackOnTitansApplication
   ```

## 🎯 How to Play

### Getting Started
1. **Launch the game** and select your difficulty mode
2. **Read the instructions** by clicking "How to Play" for detailed game mechanics
3. **Start your first game** and familiarize yourself with the interface

### Basic Gameplay
1. **Select a lane** by clicking the "Select Lane" button on any lane
2. **Purchase weapons** from the weapon shop on the right side
3. **Deploy weapons** - they will automatically attack titans in their lane
4. **Pass turns** to advance the game and spawn new titans
5. **Manage resources** - earn resources by defeating titans
6. **Survive** - don't let titans destroy all your walls!

### Strategy Tips
- **Balance your defenses**: Don't focus all resources on one lane
- **Choose weapons wisely**: Different weapons excel against different titan types
- **Monitor danger levels**: High danger indicates immediate threat
- **Plan ahead**: Save resources for later, more difficult waves
- **Watch wall health**: Low health walls need immediate attention

### Game Controls
- **Mouse**: Click to select lanes and purchase weapons
- **Pass Turn Button**: Advance the game state
- **Return to Start**: Exit current game and return to main menu

## 🏗️ Project Structure

```
attack-on-titans-tower-defense/
├── src/
│   └── game/
│       ├── engine/                 # Core game logic
│       │   ├── lanes/             # Lane management
│       │   ├── titans/            # Titan classes and behavior
│       │   ├── weapons/           # Weapon classes and factory
│       │   ├── exceptions/        # Custom exceptions
│       │   └── dataloader/        # CSV data loading
│       ├── gui/                   # User interface
│       │   ├── controller/        # MVC controller
│       │   ├── model/             # MVC model
│       │   ├── view/              # MVC views
│       │   │   └── components/    # Reusable UI components
│       │   └── styles/            # CSS styling
│       └── AttackOnTitansApplication.java  # Main entry point
├── titans.csv                     # Titan data configuration
├── weapons.csv                    # Weapon data configuration
├── .gitignore                     # Git ignore rules
└── README.md                      # This file
```

## 🎨 Architecture

The game follows the **Model-View-Controller (MVC)** architectural pattern:

- **Model** (`GameModel`): Manages game state, logic, and data
- **View** (`GameView`, `StartScreenView`, etc.): Handles UI display and user interaction
- **Controller** (`GameController`): Orchestrates communication between Model and View

### Key Components
- **Battle Engine**: Core game mechanics and turn management
- **Lane System**: Individual defensive lanes with walls and titan management
- **Weapon Factory**: Weapon creation and management system
- **Data Loader**: CSV-based configuration for titans and weapons
- **JavaFX UI**: Modern, responsive user interface

## 🔧 Configuration

### Game Data Files
The game uses CSV files for configuration:

- **`titans.csv`**: Defines titan types, stats, and spawn rates
- **`weapons.csv`**: Defines weapon types, costs, and damage values

### Customization
You can modify these files to:
- Add new titan types
- Adjust weapon balance
- Change game difficulty
- Modify spawn rates

## 🐛 Troubleshooting

### Common Issues

**Game won't start**
- Ensure Java 8+ is installed and in your PATH
- Check that JavaFX is properly configured
- Verify all CSV files are in the correct location

**Compilation errors**
- Clean and rebuild the project in Eclipse
- Check that all dependencies are resolved
- Ensure proper Java version compatibility

**Performance issues**
- Close other applications to free up memory
- Reduce window size if experiencing lag
- Check system resource usage

### Getting Help
- Check the console output for error messages
- Verify CSV file formats are correct
- Ensure all required files are present

## 🤝 Contributing

We welcome contributions! Here's how you can help:

1. **Fork the repository**
2. **Create a feature branch**: `git checkout -b feature/amazing-feature`
3. **Make your changes** and test thoroughly
4. **Commit your changes**: `git commit -m 'Add amazing feature'`
5. **Push to the branch**: `git push origin feature/amazing-feature`
6. **Open a Pull Request**

### Development Guidelines
- Follow Java coding conventions
- Add comments for complex logic
- Test your changes thoroughly
- Update documentation as needed

## 🙏 Acknowledgments

- Inspired by the Attack on Titans anime/manga series
- Built with JavaFX for modern UI development
- Uses MVC architecture for clean code organization
- CSV-based configuration for easy customization

## 📞 Support

If you encounter any issues or have questions:
- Check the troubleshooting section above
- Review the game instructions in the application
- Open an issue on GitHub with detailed information

---

**Enjoy defending humanity against the Titan invasion!** 🛡️⚔️
