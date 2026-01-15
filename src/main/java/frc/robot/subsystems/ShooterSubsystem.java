package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.RobotMap;

import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;


public class ShooterSubsystem extends SubsystemBase{
    private SparkFlex ShooterFlywheel;
    private TalonFX Indexer = new TalonFX(RobotMap.IndexerCan);

    public ShooterSubsystem() {
        ShooterFlywheel = new SparkFlex(28, MotorType.kBrushless);
        Indexer = new TalonFX(RobotMap.IndexerCan);
        
    }

    public void MoveIndex(double IndexSpeed){
        System.out.println("Index Spin LMAO");
        Indexer.setControl(new VoltageOut((-16)));
        
    }
    public void StopIndex(){
        Indexer.setControl(new VoltageOut(0));
    }

    public void RevShooter(){
        System.out.println("Shooter Spin LMAO");
        ShooterFlywheel.set(-16.0);
    }

    public void StopShooter(){
        ShooterFlywheel.set(0);
    }
}
