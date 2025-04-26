/*
 * Java CiberRato agent doing the same as min-01.mus
 */

import ciberIF.*;

public class agent
{
    ciberIF cif;

    public static void main(String[] args)
    {
        agent theAgent = new agent();

        theAgent.run();
    }

    agent()
    {
        cif = new ciberIF();
    }

    public void readSensors()
    {
        do { cif.ReadSensors(); } while (cif.GetStartButton() == false);
    }

    public void wait(int n)
    {
        for (int i = 0; i < n; i++)
            readSensors();
    }

    public void run()
    {
        /* connect to simulator */
        String name = "Topo Gigio";
        String host = "127.0.0.1";
        cif.InitRobot(name, 0, host);
        wait(1);

        /* rotate to face North */
        System.out.print("Rotating to face North\n");
        double a = -cif.GetCompassSensor() * Math.PI / 180.0;
        double v = (a * 0.5) / 16;
        cif.DriveMotors(-v, v);
        wait(1);

        wait(15);

        /* go ahead for 100 cycles */
        System.out.print("Going ahead for " + 100 + " cycles\n");
        cif.DriveMotors(0.1, 0.1);
        wait(1);

        wait(100 - 1);

        /* stop robot */
        cif.DriveMotors(0, 0);
        wait(1);

        /* signal end of run */
        cif.Finish();
        wait(1);
    }

};

