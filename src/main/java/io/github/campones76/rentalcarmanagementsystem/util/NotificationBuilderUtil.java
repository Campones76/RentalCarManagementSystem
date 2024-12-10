package io.github.campones76.rentalcarmanagementsystem.util;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.IOException;
/**
 * Utility class for creating and displaying notifications.
 * This system provides cross-platform support for showing notifications
 * using system-specific tools or APIs like Zenity (Linux), AppleScript (macOS),
 * and SystemTray (Windows).
 * Why? 'Cause I didn't like how the available options for java looked and worked.
 * I needed a simple solution that was cross-platform, easy to use and looked visually native.
 */
public class NotificationBuilderUtil {
    /**
     * Displays a notification with the specified title, message, and icon.
     *
     * <p>Based on the operating system, the method uses:</p>
     * <ul>
     *   <li><b>Linux</b>: Zenity for notifications.</li>
     *   <li><b>macOS</b>: AppleScript for notifications.</li>
     *   <li><b>Windows</b>: SystemTray for notifications.</li>
     * </ul>
     *
     * <p>If notifications are not supported on the system, an error message is printed to the console.</p>
     *
     * @param title the title of the notification
     * @param message the message content of the notification
     * @param iconPath the path to the icon to display in the notification (required for SystemTray)
     */
    public static void showNotification(String title, String message, String iconPath) {
        try {
            String os = System.getProperty("os.name");

            if (os.contains("Linux")) {
                // Use zenity for Linux notifications
                ProcessBuilder builder = new ProcessBuilder(
                        "zenity",
                        "--notification",
                        "--text=" + title + "\\n" + message);
                builder.inheritIO().start();
            } else if (os.contains("Mac")) {
                // Use AppleScript for macOS notifications
                ProcessBuilder builder = new ProcessBuilder(
                        "osascript", "-e",
                        "display notification \"" + message + "\""
                                + " with title \"" + title + "\"");
                builder.inheritIO().start();
            } else if (SystemTray.isSupported()) {
                // Use SystemTray for Windows notifications
                SystemTray tray = SystemTray.getSystemTray();
                Image image = ImageIO.read(NotificationBuilderUtil.class.getResource(iconPath));

                TrayIcon trayIcon = new TrayIcon(image, "Notification");
                trayIcon.setImageAutoSize(true);

                // Add tray icon and show message
                tray.add(trayIcon);
                trayIcon.displayMessage(title, message, TrayIcon.MessageType.INFO);

                // Remove the icon to avoid lingering
                tray.remove(trayIcon);
            } else {
                System.err.println("Notifications not supported on this OS.");
            }
        } catch (IOException | AWTException e) {
            e.printStackTrace();
        }
    }
}