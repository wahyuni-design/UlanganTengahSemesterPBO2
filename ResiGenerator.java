/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Util;

/**
 *
 * @author Asus Vivobook
 */
import java.util.Random;

public class ResiGenerator {
    public static String generateResi() {
        return "UNIS-" + new Random().nextInt(100000, 999999);
    }
}