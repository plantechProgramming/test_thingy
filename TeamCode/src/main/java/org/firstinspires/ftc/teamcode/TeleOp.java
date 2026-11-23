package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

import java.util.concurrent.TimeUnit;


@com.qualcomm.robotcore.eventloop.opmode.TeleOp
public class TeleOp extends OpMode{
    @Override
    protected void run() {
        Shooter shooter = new Shooter(shooterMotor, telemetry);
        while (opModeIsActive()){
            double shoterVel = shooter.getRawVelocity();
            shooter.variableShoot(gamepad1.dpad_up, gamepad1.dpad_down, 0.005, shoterVel);
            telemetry.addData("current vel", shoterVel);
            telemetry.update();
        }
    }

    @Override
    protected void end() {

    }
}
