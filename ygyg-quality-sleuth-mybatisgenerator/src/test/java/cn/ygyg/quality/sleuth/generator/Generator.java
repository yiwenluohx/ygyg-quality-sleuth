package cn.ygyg.quality.sleuth.generator;

import cn.quality.framework.generator.CodeGenerator;
import cn.quality.framework.generator.entity.MickeyConfig;
import cn.quality.framework.generator.task.XmlTask;
import com.google.common.collect.Sets;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;
import java.util.Set;


/**
 * Generator
 *
 * @author J·K
 * @version 1.0.0
 * @date: 2022/05/30 11:11
 */
public class Generator {

    private static DataSource getDataSource() {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        dataSource.setUrl("jdbc:mysql://192.168.10.11:3306/quality_sleuth?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=GMT%2B8&allowMultiQueries=true");
        dataSource.setUsername("quality_sleuth_dev");
        dataSource.setPassword("quality_sleuth_dev");
        return dataSource;
    }

    /**
     * 生成所有表
     */
    public static void startTest(String packagePath, String projectPath) {
        MickeyConfig config = new MickeyConfig();
        config.setBasePackage(packagePath)
                .setProjectPath(System.getProperty("user.dir") + projectPath)
                .setType(MickeyConfig.TypeEnum.MAPPER);
        new CodeGenerator(getDataSource(), config)
                .start();
    }

    /**
     * 生成entity和xml文件
     */
    public static void xmlTest(String packagePath, String projectPath, Set<String> tableSet) {
        MickeyConfig config = new MickeyConfig();
        config.setBasePackage(packagePath)
                .setTableNames(
                        tableSet
                )
                .setProjectPath(System.getProperty("user.dir") + projectPath)
                .setType(MickeyConfig.TypeEnum.MAPPER);
        new CodeGenerator(getDataSource(), config)
                .registerTask(XmlTask.class)
                .start();
    }

    /**
     * 生成指定的表
     */
    public static void tableTest(String basePackage, String projectPath, Set<String> tableSet) {
        MickeyConfig config = new MickeyConfig();
        config.setBasePackage(basePackage)
                .setTableNames(
                        Sets.newHashSet(tableSet)
                )
                .setProjectPath(System.getProperty("user.dir") + projectPath)
                .setType(MickeyConfig.TypeEnum.MAPPER);
        new CodeGenerator(getDataSource(), config)
                .start();
    }

    public static void main(String[] args) {
        String basePackage = "cn.ygyg.quality.sleuth.core.domain";
        String projectPath = "/ygyg-quality-sleuth-mybatisGenerator";

        Set<String> tableNames = Sets.newHashSet(
               //"sleuth_check_project_item_rule"
                /*"brain_check_message"*/
               /* "brain_check_item_task_detail"*/
                // "sleuth_check_project_item_rule",
                /*  "brain_project_production_batch_rel"*/
                //   "sleuth_check_project_node_setting"
//                "sleuth_check_plan_node_setting"
//                "enterprise_equipment"
//                "sleuth_check_file_standard_item",
//                "sleuth_platform_standard_item",
//                "sleuth_check_file_standard_item"
//                "sleuth_file",
//                "sleuth_file_category",
//                "sleuth_file_standard_item_setting",
//                "sleuth_platform_standard",
//                "sleuth_platform_standard_item",
//                "sleuth_platform_standard_item_modify_log",
//                "sleuth_platform_standard_item_setting",
//                "enterprise_standard_apply",
//                "enterprise_standard_apply_opt"
                //"sleuth_platform_standard"//"brain_half_check_item_task",
                //"sleuth_check_project_authorization"
 //              "sleuth_check_item_statistics",
//                "sleuth_check_statistics",
  //             "sleuth_check_item_detail_statistics"
                //"sleuth_check_dispose_info_log",
 //               "brain_operate_check_item_task",
 //               "brain_operate_check_item_task_detail",
                "sleuth_instorage_item_record"
        );

        //生成所有表
        // startTest(basePackage, projectPath);

        //生成entity和xml文件
        //xmlTest(basePackage, projectPath, tableNames);
//        生成指定的表
        tableTest(basePackage, projectPath, tableNames);

        System.out.println(">>>>>>>>>>>>>>>>>>>>>生成成功");
    }
}
