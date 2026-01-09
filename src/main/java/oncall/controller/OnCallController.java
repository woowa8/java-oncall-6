package oncall.controller;

import oncall.domain.Month;
import oncall.domain.User;
import oncall.dto.StartDto;
import oncall.dto.WorkingDto;
import oncall.repository.MonthRepository;
import oncall.service.OnCallService;
import oncall.util.InitData;
import oncall.util.InputParser;
import oncall.view.InputView;
import oncall.view.OutputView;

import java.util.List;

public class OnCallController {
    private final InputView inputView;
    private final OnCallService onCallService;
    private final OutputView outputView;

    public OnCallController() {
        inputView = new InputView(new InputParser());

        MonthRepository monthRepository = new MonthRepository();
        onCallService = new OnCallService(monthRepository);
        InitData initData = new InitData(monthRepository);

        outputView = new OutputView();
    }

    public void run() {
        // 1. startdto 받아서 service로 전달해서 day 생성, month 반환
        StartDto startDto = inputView.inputMonthAndYoil();
        Month month = onCallService.createDay(startDto);

        // 2. workingDto 받아서 service로 month랑 같이 전달
        WorkingDto workingDto = inputView.inputPerson();
        List<User> users = onCallService.assignUser(workingDto, month);

        // 3. month랑 유저 list service로 전달
        // 4. output으로 프린트
        outputView.printOnCall(onCallService.assembleDto(users, month));
    }

}
