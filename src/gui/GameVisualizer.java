package gui;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Timer;
import java.util.TimerTask;

import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class GameVisualizer extends JPanel
{
    private final Timer m_timer = initTimer();

    private static Timer initTimer()
    {
        Timer timer = new Timer("events generator", true);
        return timer;
    }

    private volatile double m_robotPositionX = 100;
    private volatile double m_robotPositionY = 100;
    private volatile double m_robotDirection = 0;

    private volatile int m_targetPositionX = 150;
    private volatile int m_targetPositionY = 100;

    private static final double maxVelocity = 0.1;
    private static final double maxAngularVelocity = 0.003;

    private volatile boolean m_atTarget = false;

    public GameVisualizer()
    {
        setFocusable(true);
        setRequestFocusEnabled(true);
        setBackground(Color.WHITE);

        m_timer.schedule(new TimerTask()
        {
            @Override
            public void run()
            {
                onRedrawEvent();
            }
        }, 0, 50);

        m_timer.schedule(new TimerTask()
        {
            @Override
            public void run()
            {
                onModelUpdateEvent();
            }
        }, 0, 10);

        addMouseListener(new MouseAdapter()
        {
            @Override
            public void mousePressed(MouseEvent e)
            {
                requestFocusInWindow();
                handleClick(e.getPoint());
            }
        });

        setDoubleBuffered(true);
    }

    private void handleClick(Point clickPoint)
    {
        SwingUtilities.invokeLater(() -> {
            m_targetPositionX = clickPoint.x;
            m_targetPositionY = clickPoint.y;
            m_atTarget = false;
            repaint();
        });
    }

    private void boundRobotPosition()
    {
        if (m_robotPositionX < 0) m_robotPositionX = 0;
        if (m_robotPositionX > getWidth()) m_robotPositionX = getWidth();
        if (m_robotPositionY < 0) m_robotPositionY = 0;
        if (m_robotPositionY > getHeight()) m_robotPositionY = getHeight();
    }

    protected void onRedrawEvent()
    {
        EventQueue.invokeLater(this::repaint);
    }

    private static double distance(double x1, double y1, double x2, double y2)
    {
        double diffX = x1 - x2;
        double diffY = y1 - y2;
        return Math.sqrt(diffX * diffX + diffY * diffY);
    }

    private static double angleTo(double fromX, double fromY, double toX, double toY)
    {
        double diffX = toX - fromX;
        double diffY = toY - fromY;
        return asNormalizedRadians(Math.atan2(diffY, diffX));
    }

    protected void onModelUpdateEvent()
    {
        if (m_atTarget)
        {
            return;
        }

        double distance = distance(m_targetPositionX, m_targetPositionY,
                m_robotPositionX, m_robotPositionY);

        if (distance < 2.0)
        {
            m_robotPositionX = m_targetPositionX;
            m_robotPositionY = m_targetPositionY;
            m_atTarget = true;
            return;
        }

        double velocity = maxVelocity;
        double angleToTarget = angleTo(m_robotPositionX, m_robotPositionY,
                m_targetPositionX, m_targetPositionY);
        double angularVelocity = 0;

        double angleDifference = angleToTarget - m_robotDirection;

        while (angleDifference > Math.PI) angleDifference -= 2 * Math.PI;
        while (angleDifference < -Math.PI) angleDifference += 2 * Math.PI;

        if (Math.abs(angleDifference) > 0.02)
        {
            if (angleDifference > 0)
            {
                angularVelocity = maxAngularVelocity;
            }
            else
            {
                angularVelocity = -maxAngularVelocity;
            }
        }

        if (distance < 30)
        {
            velocity = maxVelocity * (distance / 30.0);
            velocity = Math.max(velocity, 0.02);
        }

        moveRobot(velocity, angularVelocity, 10);
        boundRobotPosition();

        double newDistance = distance(m_targetPositionX, m_targetPositionY,
                m_robotPositionX, m_robotPositionY);
        if (newDistance < 2.0)
        {
            m_robotPositionX = m_targetPositionX;
            m_robotPositionY = m_targetPositionY;
            m_atTarget = true;
        }
    }

    private static double applyLimits(double value, double min, double max)
    {
        if (value < min)
            return min;
        if (value > max)
            return max;
        return value;
    }

    private void moveRobot(double velocity, double angularVelocity, double duration)
    {
        velocity = applyLimits(velocity, 0, maxVelocity);
        angularVelocity = applyLimits(angularVelocity, -maxAngularVelocity, maxAngularVelocity);

        if (velocity < 0.001)
        {
            m_robotDirection = asNormalizedRadians(m_robotDirection + angularVelocity * duration);
            return;
        }

        if (Math.abs(angularVelocity) < 1e-10)
        {
            double newX = m_robotPositionX + velocity * duration * Math.cos(m_robotDirection);
            double newY = m_robotPositionY + velocity * duration * Math.sin(m_robotDirection);
            m_robotPositionX = newX;
            m_robotPositionY = newY;
        }
        else
        {
            double newX = m_robotPositionX + velocity / angularVelocity *
                    (Math.sin(m_robotDirection + angularVelocity * duration) -
                            Math.sin(m_robotDirection));
            if (!Double.isFinite(newX))
            {
                newX = m_robotPositionX + velocity * duration * Math.cos(m_robotDirection);
            }
            double newY = m_robotPositionY - velocity / angularVelocity *
                    (Math.cos(m_robotDirection + angularVelocity * duration) -
                            Math.cos(m_robotDirection));
            if (!Double.isFinite(newY))
            {
                newY = m_robotPositionY + velocity * duration * Math.sin(m_robotDirection);
            }
            m_robotPositionX = newX;
            m_robotPositionY = newY;
        }

        double newDirection = asNormalizedRadians(m_robotDirection + angularVelocity * duration);
        m_robotDirection = newDirection;
    }

    private static double asNormalizedRadians(double angle)
    {
        while (angle < 0)
        {
            angle += 2*Math.PI;
        }
        while (angle >= 2*Math.PI)
        {
            angle -= 2*Math.PI;
        }
        return angle;
    }

    private static int round(double value)
    {
        return (int)(value + 0.5);
    }

    @Override
    public void paint(Graphics g)
    {
        super.paint(g);

        Graphics2D g2d = (Graphics2D) g;

        g2d.setColor(Color.WHITE);
        g2d.fillRect(0, 0, getWidth(), getHeight());

        g2d.setColor(Color.RED);
        g2d.drawRect(0, 0, getWidth() - 1, getHeight() - 1);

        drawTarget(g2d, m_targetPositionX, m_targetPositionY);

        // Рисуем робота
        drawRobot(g2d, round(m_robotPositionX), round(m_robotPositionY), m_robotDirection);
    }

    private void drawRobot(Graphics2D g, int x, int y, double direction)
    {
        // Сохраняем старую трансформацию
        java.awt.geom.AffineTransform old = g.getTransform();

        // Применяем поворот
        g.rotate(direction, x, y);

        // Рисуем робота
        g.setColor(Color.MAGENTA);
        g.fillOval(x - 15, y - 5, 30, 10);
        g.setColor(Color.BLACK);
        g.drawOval(x - 15, y - 5, 30, 10);

        // Глаз
        g.setColor(Color.WHITE);
        g.fillOval(x + 5, y - 2, 5, 5);
        g.setColor(Color.BLACK);
        g.drawOval(x + 5, y - 2, 5, 5);

        // Восстанавливаем трансформацию
        g.setTransform(old);
    }

    private void drawTarget(Graphics2D g, int x, int y)
    {
        g.setColor(Color.GREEN);
        g.fillOval(x - 5, y - 5, 10, 10);
        g.setColor(Color.BLACK);
        g.drawOval(x - 5, y - 5, 10, 10);

        g.drawLine(x - 8, y, x + 8, y);
        g.drawLine(x, y - 8, x, y + 8);
    }
}