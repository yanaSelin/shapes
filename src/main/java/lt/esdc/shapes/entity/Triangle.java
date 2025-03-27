package lt.esdc.shapes.entity;

import java.util.List;

// TODO: да, абстрактные геттеры, но рекорды удобные,
//  дефолтную реализацию не хочется делать: зачем писать то, что можно не писать
//  абстрактный клас в рекорде не унаследуешь
//  не выставлять - тоже не вариант, нужно же получать данные

/**
 * Interface representing a triangle with vertices.
 */
public interface Triangle {
  /**
   * Gets the vertices of the triangle.
   *
   * @return a list of points representing the vertices of the triangle
   */
  List<Point> getVertices();
}
