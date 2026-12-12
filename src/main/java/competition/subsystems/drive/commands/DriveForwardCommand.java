package competition.subsystems.drive.commands;

import xbot.common.command.BaseCommand;
import competition.subsystems.drive.DriveSubsystem;
import competition.subsystems.pose.PoseSubsystem;

import javax.inject.Inject;


public class DriveForwardCommand extends BaseCommand {

    DriveSubsystem drive;
    PoseSubsystem pose;
    double targetDistance;
    double currentPosition;
    double error;
    double velocity;
    double prevError;
    double power;
    double startDistance;


    @Inject
    public DriveForwardCommand(DriveSubsystem driveSubsystem, PoseSubsystem poseSubsystem, double distance) {
        this.pose = poseSubsystem;
        this.drive = driveSubsystem;
        startDistance = distance;
    }
    @Override
    public void initialize() {
        targetDistance = startDistance;
        targetDistance += pose.getPosition();
    }
    @Override
    public void execute() {
        currentPosition = pose.getPosition();
        error = targetDistance - currentPosition;
        velocity = prevError - error;
        power = 0.5 * error - 15*velocity;
        drive.tankDrive(power,power);
        prevError = error;
    }

    @Override
    public boolean isFinished() {
        return (error <= 0.1 && velocity <= 0.002);
    }
}
