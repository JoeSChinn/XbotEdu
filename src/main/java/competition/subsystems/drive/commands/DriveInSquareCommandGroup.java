package competition.subsystems.drive.commands;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import xbot.common.command.BaseSequentialCommandGroup;
import competition.subsystems.drive.DriveSubsystem;
import competition.subsystems.pose.PoseSubsystem;

import javax.inject.Inject;

public class DriveInSquareCommandGroup extends BaseSequentialCommandGroup {
    @Inject
    public DriveInSquareCommandGroup(DriveSubsystem driveSubsystem, PoseSubsystem poseSubsystem) {
        var driveInSquareGroup = new SequentialCommandGroup(
            new DriveForwardCommand(driveSubsystem, poseSubsystem,2),
            new TurnLeft90DegreesCommand(driveSubsystem, poseSubsystem),
            new DriveForwardCommand(driveSubsystem, poseSubsystem,2),
            new TurnLeft90DegreesCommand(driveSubsystem, poseSubsystem),
            new DriveForwardCommand(driveSubsystem, poseSubsystem,2),
            new TurnLeft90DegreesCommand(driveSubsystem, poseSubsystem),
            new DriveForwardCommand(driveSubsystem, poseSubsystem,2),
            new TurnLeft90DegreesCommand(driveSubsystem, poseSubsystem)
        );

         this.addCommands(driveInSquareGroup);
    }
}
