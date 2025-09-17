package xyz.hw2.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 分页结果封装类
 * 用于封装分页查询的结果，包括总记录数和当前页的数据列表
 *
 * @param <T> 泛型参数，表示分页数据的具体类型
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageResult<T> {
    private Long total; // 总记录数
    private List<T> rows; // 当前页的数据列表
}
