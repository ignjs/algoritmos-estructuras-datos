package com.danielblanco.algoritmosestructuras.arraysstringshashtables._02_two_sum;

import java.util.Map;

/*
 * Dado un array de números enteros y un target, retorna los índices de dos
 * números para los que la suma de ambos sea igual al target.
 *
 * Puedes asumir que hay solamente una solución.
 *
 * Ejemplo 1:
 *  Input: nums = [9,2,5,6], target = 7
 *  Output: [1,2]
 *  Explicación: nums[1] + nums[2] == 7, devolvemos [1, 2].
 *
 * Ejemplo 2:
 *  Input: nums = [9,2,5,6], target = 100
 *  Output: null
 */
public class TwoSum {

  /*
   * La idea es utilizar un HashMap para almacenar los números que hemos visto
   * hasta ahora junto con sus índices. A medida que recorremos el array, para
   * cada número, calculamos su complemento (target - número actual) y verificamos
   * si ese complemento ya está en el HashMap. Si está, hemos encontrado la solución
   * y devolvemos los índices. Si no está, añadimos el número actual y su índice
   * al HashMap y continuamos.
   */

  public int[] twoSum(int[] nums, int target) {
    if (nums == null || nums.length < 2) {
      return null;
    }
    Map<Integer, Integer> map = new java.util.HashMap<Integer, Integer>();
    for (int i = 0; i < nums.length; i++) {
      if(map.containsKey(target - nums[i])) {
        return new int[] {map.get(target - nums[i]), i};
      }
      map.put(nums[i], i);
    }
    return null;
  }
}
