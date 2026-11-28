package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class GetVelocity {
    DcMotorEx motor;
    Telemetry telemetry;
    double ticksPerRevolution = 537;

    public GetVelocity(DcMotorEx motor, Telemetry telemetry) {
        this.motor = motor;
        this.telemetry = telemetry;
    }

    private static final ElapsedTime timer = new ElapsedTime();
    private final int MILLISECONDS_TO_MINUTE = 60000;

    public double getRawVelocity() {
        double tickVelocity = motor.getVelocity()/1000; // in ticks/mills
        return (tickVelocity * MILLISECONDS_TO_MINUTE) / ticksPerRevolution;
    }
}
