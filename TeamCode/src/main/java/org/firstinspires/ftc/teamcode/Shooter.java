package org.firstinspires.ftc.teamcode;

import com.ThermalEquilibrium.homeostasis.Controllers.Feedback.BasicPID;
import com.ThermalEquilibrium.homeostasis.Parameters.PIDCoefficients;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class Shooter {
    DcMotorEx shooter;
    Telemetry telemetry;
    public static double Kd = 0;
    public static double Ki = 0;
    public static double Kp = 0.5;
    int ticksPerRevolution = 28;
    public Shooter(DcMotorEx shooter, Telemetry telemetry){
        this.shooter = shooter;
        this.telemetry = telemetry;
    }
    BasicPID pid = new BasicPID(new PIDCoefficients(Kp,Ki,Kd));
    public void shootAtPow(double pow, double currVel){
        shooter.setPower(pid.calculate(currVel, pow*6000));
    }
    boolean prevMore = false;
    boolean prevLess = false;
    double variablePower = 0;
    public void variableShoot(boolean more, boolean less, double jumps, double currVel){
        if(more && !prevMore){variablePower += jumps;}
        else if(less && !prevLess){
            variablePower -= jumps;
        }
        if (variablePower >= 0.8){
            variablePower = 0.8;
        }
        prevLess = less;
        prevMore = more;
        telemetry.addData("wanted vel", variablePower*6000);
        shootAtPow(variablePower, currVel);
    }
    private static final ElapsedTime timer = new ElapsedTime();
    private long prevEncoder = 0;
    private double prevTime = 0;
    private double prevVelocity = 0;
    private final int MILLISECONDS_TO_MINUTE = 60000;
    public double getRawVelocity() {
        long curEncoder = shooter.getCurrentPosition();
        double curTime = timer.milliseconds();

        double timeDiff = curTime - prevTime;
        long encoderDiff = curEncoder - prevEncoder;

        double tickVelocity = encoderDiff / timeDiff; // ticks/milliseconds
        double velocity = (tickVelocity * MILLISECONDS_TO_MINUTE) / ticksPerRevolution;

        prevTime = curTime;

        if(encoderDiff == 0){
            return prevVelocity;
        }

        prevEncoder = curEncoder;
        prevVelocity = velocity;
        return velocity;
    }
}
