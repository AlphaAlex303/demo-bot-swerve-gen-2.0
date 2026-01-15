package frc.robot.Command;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.ShooterSubsystem;

public class shoot extends Command {

    ShooterSubsystem shooterSubsystem;
    public shoot(ShooterSubsystem shooterSubsystem) {

        this.shooterSubsystem = shooterSubsystem ;
    }

        @Override
    public void execute() {
        //This gets called when the input is given. You should put the command that needs to run here.
        SmartDashboard.putBoolean("Shooting", true);
        System.out.println("Shooting");
        shooterSubsystem.RevShooter();
    }

    
    @Override
    public void end(boolean interrupted) {
        //this gets called when the input stops being given. So you should put a stop motor command here for example. 
        SmartDashboard.putBoolean("Shooting", false);
        shooterSubsystem.StopShooter();
    }

    @Override
    public boolean isFinished(){
        //If true is returned, the command will stop being run. Can be used to check if a encoder is at right place or limit switch is press (for example)
        return false;
    }

    
}
