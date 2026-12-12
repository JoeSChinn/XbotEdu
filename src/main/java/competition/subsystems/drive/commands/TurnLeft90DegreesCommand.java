package competition.subsystems.drive.commands;

import javax.inject.Inject;

import xbot.common.command.BaseCommand;
import competition.subsystems.drive.DriveSubsystem;
import competition.subsystems.pose.PoseSubsystem;

public class TurnLeft90DegreesCommand extends BaseCommand {

    DriveSubsystem drive;
    PoseSubsystem pose;
    double goalRotation;
    double currentRotation;
    double error;
    double power;
    double velocity;
    double prevError;

    @Inject
    public TurnLeft90DegreesCommand(DriveSubsystem driveSubsystem, PoseSubsystem pose) {
        this.drive = driveSubsystem;
        this.pose = pose;
    }

    @Override
    public void initialize() {
        goalRotation = Math.IEEEremainder(pose.getCurrentHeading().getDegrees(), 360) + 90;
    }

    @Override
    public void execute() {
        currentRotation = pose.getCurrentHeading().getDegrees();
        error = Math.IEEEremainder(goalRotation - currentRotation, 360);
        power = 0.10 * error - 1.5 * velocity;
        drive.tankDrive(-power, power);
        velocity = prevError - error;
        prevError = error;
    }

    @Override
    public boolean isFinished(){
        return (error <= 0.1 && velocity <= 0.05);
    }
}
