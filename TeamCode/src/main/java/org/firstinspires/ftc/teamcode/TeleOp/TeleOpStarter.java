package org.firstinspires.ftc.teamcode.TeleOp;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.teamcode.Formula;
@Config
@TeleOp(name="TeleOpStarter", group="Linear OpMode")
public class TeleOpStarter extends OpMode {

    private Formula formula = new Formula(); //Cele mai bune formule
    public DcMotor LFMotor = null;
    public DcMotor LBMotor = null;
    public DcMotor RFMotor = null;
    public DcMotor RBMotor = null;
    public DcMotor TurretMotor1 = null, TurretMotor2 = null;
    public CRServo Intermediar1,Intermediar2 = null;
    public DcMotor Intake = null;

    public void init()
    {
        formula.init(hardwareMap, gamepad1);
        LFMotor = hardwareMap.get(DcMotor.class, "lf");
        LBMotor = hardwareMap.get(DcMotor.class, "lb");
        RFMotor = hardwareMap.get(DcMotor.class, "rf");
        RBMotor = hardwareMap.get(DcMotor.class, "rb");
        TurretMotor1 = hardwareMap.get(DcMotor.class, "tm1");
        //TurretMotor2 = hardwareMap.get(DcMotor.class, "tm2");
        //Intermediar1 = hardwareMap.get(CRServo.class, "int1");
        //Intermediar2 = hardwareMap.get(CRServo.class, "int2");
        Intake = hardwareMap.get(DcMotor.class,"intake");
       // Intermediar2.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    public void start()
    {

    }

    public void loop()
    {
        formula.driveJoystick(); //Face tot ce trebe baiatu


        if(gamepad1.right_trigger>0){
            Intake.setPower(1);
        }
        else if(gamepad1.left_trigger>0){
            Intake.setPower(-1);
        }
        else{
            Intake.setPower(0);
        }

        if(gamepad1.x){
            TurretMotor1.setPower(1);
        }
        else if(gamepad1.y){
            TurretMotor1.setPower(-1);
        }
        else{
            TurretMotor1.setPower(0);
        }


    }
}
