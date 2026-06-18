package com.example.plan.service;
/** @author PLanxuli */
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.plan.dto.AcceptanceRequest;
import com.example.plan.dto.ResultSubmitRequest;
import com.example.plan.entity.PlanResult;
import com.example.plan.utils.AuthUser;
import com.example.plan.vo.ResultVO;

import java.util.List;

public interface PlanResultService extends IService<PlanResult> {
    ResultVO submitResult(ResultSubmitRequest request, AuthUser employee);

    ResultVO getResultDetail(Long resultId, AuthUser currentUser);

    List<ResultVO> listMyResults(AuthUser employee, String status);

    List<ResultVO> listResultsForLeader(String status);

    ResultVO acceptResult(Long resultId, AcceptanceRequest request, AuthUser leader);
}
