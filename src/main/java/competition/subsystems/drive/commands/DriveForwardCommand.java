package competition.subsystems.drive.commands;

import xbot.common.command.BaseCommand;
import competition.subsystems.drive.DriveSubsystem;
import competition.subsystems.pose.PoseSubsystem;

import javax.inject.Inject;


public class DriveForwardCommand extends BaseCommand {

    DriveSubsystem drive;
    PoseSubsystem pose;
    double targetDistance;

    @Inject
    public DriveForwardCommand(DriveSubsystem driveSubsystem, PoseSubsystem pose) {
        this.drive = driveSubsystem;
        this.pose = pose;
    }

    public void setDriveTime(double distance) {
        targetDistance = distance;
    }

    @Override
    public void execute() {
    

    }

}
