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


    @Inject
    public DriveForwardCommand(DriveSubsystem driveSubsystem, PoseSubsystem poseSubsystem, double distance) {
        this.pose = poseSubsystem;
        this.drive = driveSubsystem;
        targetDistance = distance + pose.getPosition();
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
    public boolean isFinished(){
        return targetDistance - currentPosition <= 0.01;
    }
}
