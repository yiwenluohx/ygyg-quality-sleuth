package cn.ygyg.quality.sleuth.application.service.api;

import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.*;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandard;
import cn.ygyg.quality.sleuth.core.domain.model.bo.PlatformStandardQueryBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.PlatformStandardQueryCmd;
import com.github.pagehelper.Page;

import java.util.Date;
import java.util.List;

/**
 * 文件标准项
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/11/11 10:26
 */
public interface PlatformStandardAppService {


    /**
     * 删除标准
     *
     * @param platformStandardId
     */
    String delete(Long platformStandardId);


    /**
     * 待生效回撤
     *
     * @param platformStandardId
     */
    String undo(Long platformStandardId);


    /**
     * 发布
     *
     * @param platformStandardId
     * @param effectiveDate
     * @return
     */
    String publish(Long platformStandardId, Date effectiveDate);

    /**
     * 创建
     *
     * @param categoryUniqueCode
     * @param standardName
     * @param copyStandardId
     * @return
     */
    SleuthPlatformStandard create(String categoryUniqueCode, String standardName, Long copyStandardId);


    /**
     * 新增版本
     *
     * @param platformStandardUniqueCode
     * @return
     */
    SleuthPlatformStandard versionAdd(String platformStandardUniqueCode);

    /**
     * 平台标准列表查询
     *
     * @param cmd
     * @return
     */
    Page<PlatformStandardQueryBo> queryWithPage(PlatformStandardQueryCmd cmd);

    /**
     * 设置适用范围
     *
     * @param scopeCmd
     */
    void setScope(StandardScopeCmd scopeCmd);

    /**
     * 设置适用范围信息回显
     *
     * @param platformStandardUniqueCode
     * @return
     */
    StandardScopeBo queryScope(String platformStandardUniqueCode);

    /**
     * 根据类目查询标准名
     *
     * @param categoryUniqueCode
     * @return
     */
    List<StandardNameBo> standardNameQuery(String categoryUniqueCode);

    /**
     * 根据类目查询标准
     *
     * @param categoryUniqueCode
     * @return
     */
    List<StandardInfoBo> queryStandard(String categoryUniqueCode);

    /**
     * 标准详情带版本信息
     *
     * @param standardDetailCmd
     * @return
     */
    StandardDetailBo standardDetailQuery(StandardDetailCmd standardDetailCmd);

    /**
     * 加载文件指标项
     *
     * @param fileCmd
     */
    List<String> loadFileItems(StandardFileCmd fileCmd);

    /**
     * 移除文件指标项
     *
     * @param fileCmd
     */
    void removeFileItem(StandardFileCmd fileCmd);

    /**
     * 移除平台指标项
     *
     * @param itemId
     * @return
     */
    List<String> removePlatformItem(Long itemId);

    /**
     * 删除文件
     *
     * @param fileRemoveCmd
     * @return
     */
    Boolean removeFile(FileRemoveCmd fileRemoveCmd);


    /**
     * 保存指标项
     *
     * @param itemCmd
     */
    void saveOrUpdate(PlatformItemCmd itemCmd);

    /**
     * 质量标准项 列表
     *
     * @param checkFileId
     * @return
     */
    PagedResultVo<PlatformStandardItemBo> platformStandardItemService(StandardItemQueryCmd checkFileId);

    /**
     * 标准项详情
     *
     * @param itemId
     * @return
     */
    StandardItemDetailBo standardItemDetailQuery(Long itemId);

    /**
     * 文件添加
     *
     * @param standardFileCmd
     * @return
     */
    Boolean StandardFileAdd(StandardFileCmd standardFileCmd);

    /**
     * 标准中的文件列表
     *
     * @param aLong
     * @return
     */
    List<CategoryFileSearchBo> standardFileQuery(Long aLong);

    /**
     * 类目下项分组
     * @param platformStandardId
     * @return
     */
    List<String> fileItemGroupQuery(Long platformStandardId);

    /**
     * 查看标准值信息
     * @param itemInfoCmd
     * @return
     */
    PlatformStandardSettingBo queryStandardItemInfo(ItemInfoCmd itemInfoCmd);
}
