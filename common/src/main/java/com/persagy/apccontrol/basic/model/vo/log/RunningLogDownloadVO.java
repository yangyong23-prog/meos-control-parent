package com.persagy.apccontrol.basic.model.vo.log;


import org.apache.fesod.sheet.annotation.ExcelIgnoreUnannotated;
import org.apache.fesod.sheet.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 运行日志VO
 */
@ExcelIgnoreUnannotated
@Data
public class RunningLogDownloadVO {
    
    @TableField(exist = false)
    @ExcelProperty(value = "日志分类", order = 1)
    private String logCategory;
    
    @ExcelProperty(value = "日志标识", order = 2)
    private String logType;
    
    @Schema(description = "操作人名称(默认'系统')")
    @ExcelProperty(value = "操作人", order = 3)
    private String createUser;
    
    @Schema(description = "操作对象名称")
    @ExcelProperty(value = "操作对象", order = 4)
    private String objectName;
    
    @Schema(description = "操作内容")
    @ExcelProperty(value = "操作内容", order = 5)
    private String contentDesc;
    
    @ExcelProperty(value = "生效时间", order = 6)
    @TableField(exist = false)
    private String effectTime;
    
    @ExcelProperty(value = "操作原因", order = 7)
    private String reason;
    
    @ExcelProperty(value = "操作时间", order = 0)
    @TableField(exist = false)
    private String logTime;
    
}
