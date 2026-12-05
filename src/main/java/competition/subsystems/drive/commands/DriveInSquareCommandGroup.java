package competition.subsystems.drive.commands;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import xbot.common.command.BaseSequentialCommandGroup;
import competition.subsystems.drive.DriveSubsystem;
import competition.subsystems.pose.PoseSubsystem;
import competition.subsystems.drive.commands.DriveForwardCommand;
import competition.subsystems.drive.commands.TurnLeft90DegreesCommand;

public class DriveInSquareCommandGroup extends BaseSequentialCommandGroup {

    public DriveInSquareCommandGroup(DriveSubsystem driveSubsystem,
                                     DriveForwardCommand driveForwardCommand,
                                     TurnLeft90DegreesCommand turnLeft90DegreesCommand) {
        var driveInSquare = new SequentialCommandGroup(
            driveForwardCommand,
                turnLeft90DegreesCommand,
                driveForwardCommand,
                turnLeft90DegreesCommand,
                driveForwardCommand,
                turnLeft90DegreesCommand,
                driveForwardCommand,
                turnLeft90DegreesCommand
        );
    }
}
