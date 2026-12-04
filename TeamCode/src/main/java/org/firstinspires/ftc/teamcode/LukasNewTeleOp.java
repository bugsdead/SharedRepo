
package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp(name = "LukasNewTeleOp")
public class LukasNewTeleOp extends LinearOpMode {

    // Motors
    private DcMotor frontRight = null;
    private DcMotor frontLeft = null;
    private DcMotor backLeft = null;
    private DcMotor backRight = null;

    @Override
    public void runOpMode() {

        // Initializing
        frontRight = hardwareMap.get(DcMotor.class, "frontRight");
        frontLeft = hardwareMap.get(DcMotor.class, "frontLeft");
        backRight = hardwareMap.get(DcMotor.class, "backRight");
        backLeft = hardwareMap.get(DcMotor.class, "backLeft");

        frontLeft.setDirection(DcMotorSimple.Direction.FORWARD);
        frontRight.setDirection(DcMotorSimple.Direction.FORWARD);
        backLeft.setDirection(DcMotorSimple.Direction.FORWARD);
        backRight.setDirection(DcMotorSimple.Direction.FORWARD);

        frontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        frontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        backRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        backLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        waitForStart();

        while (opModeIsActive()) {

            double DEADZONE = 0.2;

            // Read both joysticks
            double leftY = Math.abs(gamepad1.left_stick_y) > DEADZONE
                    ? -gamepad1.left_stick_y : 0;

            double rightY = Math.abs(gamepad1.right_stick_y) > DEADZONE
                    ? -gamepad1.right_stick_y : 0;

            double leftX = Math.abs(gamepad1.left_stick_x) > DEADZONE
                    ? gamepad1.left_stick_x : 0;

            double rightX = Math.abs(gamepad1.right_stick_x) > DEADZONE
                    ? gamepad1.right_stick_x : 0;

            // Calculate movement
            double forward = (leftY + rightY) / 2;
            double strafe = (leftX + rightX) / 2;
            double turn = (leftY - rightY) / 2;

            // Mecanum drive calculations
            double fl = -forward + strafe - turn;
            double fr = forward + strafe + turn;
            double bl = -forward - strafe + turn;
            double br = forward - strafe - turn;

            // Normalize motor powers
            double max = Math.max(1.0,
                    Math.max(Math.abs(fl),
                            Math.max(Math.abs(fr),
                                    Math.max(Math.abs(bl), Math.abs(br)))));

            frontLeft.setPower(fl / max);
            frontRight.setPower(fr / max);
            backLeft.setPower(bl / max);
            backRight.setPower(br / max);
        }
    }
}

