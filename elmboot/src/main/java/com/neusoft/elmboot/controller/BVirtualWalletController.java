package com.neusoft.elmboot.controller;

import com.neusoft.elmboot.po.BVirtualWallet;
import com.neusoft.elmboot.po.CommonResult;
import com.neusoft.elmboot.service.BVirtualWalletService;

import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//@RefreshScope //开启动态刷新
@RestController
@RequestMapping("/BVirtualWallet")
public class BVirtualWalletController {
    @Autowired
    private BVirtualWalletService bVirtualWalletService;

    @GetMapping("/BusinessId")
    public CommonResult<BVirtualWallet> getVirtualWalletByBusinessId(BVirtualWallet bVirtualWallet) {
        return new CommonResult(200, "success", bVirtualWalletService.getVirtualWalletByBusinessId(bVirtualWallet.getBusinessId()));
    }

}
