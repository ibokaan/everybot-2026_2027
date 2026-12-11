package frc.robot.subsystems;

import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;
import edu.wpi.first.wpilibj.motorcontrol.MotorController;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

/**
 * DriveSubsystem
 * Robotun sürüşünden sorumlu alt sistemdir.
 * Sol ve sağ motorları kontrol eder.
 */ 
public class DriveSubsystem extends SubsystemBase {

    // Sol ve sağ motor tanımları
    private final MotorController leftMotor;
    private final MotorController rightMotor;

    // DifferentialDrive objesi
    private final DifferentialDrive drive;

    public DriveSubsystem() {

        // PWM portları (örnek olarak 0 ve 1 kullanıldı)
        leftMotor = new PWMSparkMax(0);
        rightMotor = new PWMSparkMax(1);

        // Mekanik yapı sebebiyle sağ motor ters çevrilir
        rightMotor.setInverted(true);

        // DifferentialDrive kurulumu
        drive = new DifferentialDrive(leftMotor, rightMotor);
    }

    /**
     * Arcade drive ile robotu sürer
     * @param speed ileri-geri hareket
     * @param rotation sağ-sol dönüş
     */
    public void arcadeDrive(double speed, double rotation) {
        drive.arcadeDrive(speed, rotation);
    }
}
