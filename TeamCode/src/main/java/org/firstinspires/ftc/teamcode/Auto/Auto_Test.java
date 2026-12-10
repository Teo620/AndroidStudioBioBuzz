package org.firstinspires.ftc.teamcode.Auto;

import com.pedropathing.follower.Follower;

import com.pedropathing.math.Pose;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;
import org.firstinspires.ftc.teamcode.Formula;
@Autonomous
public class Auto_Test extends OpMode {

    private Follower follower;
    private Formula formula = new Formula();

    private final Pose startPose = new Pose(20,123,Math.toRadians(0));
    private final Pose shootPose = new Pose(59,(84),Math.toRadians(0));

    public void init(){

    }

    public void start(){

    }

    public void loop(){

    }
}
