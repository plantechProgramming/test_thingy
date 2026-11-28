package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

import java.util.concurrent.TimeUnit;


@com.qualcomm.robotcore.eventloop.opmode.TeleOp
public class TeleOp extends OpMode{
    ElapsedTime elapsedTime = new ElapsedTime();
    @Override
    protected void run() {
        LynxModule controlHub = hardwareMap.getAll(LynxModule.class).get(0);
        controlHub.setBulkCachingMode(LynxModule.BulkCachingMode.AUTO);
        GetVelocity getVelocity = new GetVelocity(motor, telemetry);
        while (opModeIsActive()){
            elapsedTime.reset();
            long motorPos = motor.getCurrentPosition();
            telemetry.addData("motor pos", motorPos);
            telemetry.addData("velocity", getVelocity.getRawVelocity());
            motor.setPower(1);
//            variableShoot(gamepad1.dpad_up, gamepad1.dpad_down, 0.01);
            telemetry.update();
            System.out.println("loop time" + elapsedTime.milliseconds());
        }
    }
    boolean prevMore = false;
    boolean prevLess = false;
    double variablePower = 0;
    public double getVariableShoot(boolean more, boolean less, double jumps){
        if(more && !prevMore){variablePower += jumps;}
        else if(less && !prevLess){
            variablePower -= jumps;
        }
        if (variablePower >= 0.7){
            variablePower = 0.7;
        }
        prevLess = less;
        prevMore = more;
        return variablePower;
    }

    public void variableShoot(boolean more, boolean less, double jumps){
       motor.setPower(getVariableShoot(more, less, jumps));
    }

    @Override
    protected void end() {

    }
}
