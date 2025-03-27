package lt.esdc.shapes.entity;

// TODO: да, абстрактные геттеры, но рекорды удобные,
//  дефолтную реализацию не хочется делать: зачем писать то, что можно не писать
//  абстрактный клас в рекорде не унаследуешь
//  не выставлять - тоже не вариант, нужно же получать данные

/**
 * Interface representing a point with x and y coordinates.
 */
public interface Point {
  /**
   * Gets the x-coordinate of the point.
   *
   * @return the x-coordinate
   */
  double getX();

  /**
   * Gets the y-coordinate of the point.
   *
   * @return the y-coordinate
   */
  @SuppressWarnings("checkstyle:MethodName")
  double getY();
}
