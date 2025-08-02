package com.itzhihao.luojun.controller.clientController;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itzhihao.luojun.common.R;
import com.itzhihao.luojun.entity.Users;
import com.itzhihao.luojun.service.UsersService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

@Slf4j
@RestController
@RequestMapping("/client/employee")
public class ClientUsersController {
    @Autowired(required = false)
    private UsersService usersService;

    @PostMapping("/login")
    public R<Users> login(HttpServletRequest request, @RequestBody Users users){

        String password = users.getPassword();
        password = DigestUtils.md5DigestAsHex(password.getBytes());

        LambdaQueryWrapper<Users> queryChainWrapper = new LambdaQueryWrapper<>();
        queryChainWrapper.eq(Users::getNickname, users.getNickname());
        Users emp = usersService.getOne(queryChainWrapper);

        if (emp == null){
            return R.error("登录失败!");
        }
        if (!emp.getPassword().equals(password)){
            return R.error("登录失败!");
        }
        if(emp.getStatus() == 0){
            return R.error("账号已禁用!");
        }
        request.getSession().setAttribute("employee",emp.getId());
        return R.success(emp);
    }

    @PostMapping("/logout")
    public R<String> logout(HttpServletRequest request){
        request.getSession().removeAttribute("employee");
        return R.success("退出成功!");

    }

    @PostMapping
    public R<String> save(HttpServletRequest request,@RequestBody Users users){
        log.info("新增员工,员工信息:{}", users.toString());
        users.setPassword(DigestUtils.md5DigestAsHex("admin123".getBytes()));
//        employee.setCreateTime(LocalDateTime.now());
//        employee.setUpdateTime(LocalDateTime.now());
//        //获取当前登陆人的id
//        Long empId = (Long) request.getSession().getAttribute("employee");
//        employee.setCreateUser(empId);
//        employee.setUpdateUser(empId);
        usersService.save(users);

        return R.success("新增员工成功!");
    }


    /**
     * 员工信息分页查询
     * @param page
     * @param pageSize
     * @param name
     * @return
     */
    @GetMapping("/page")
    public R<Page> page(int page, int pageSize, String name){
        log.info("page = {},pageSize = {},name = {}" ,page,pageSize,name);

        //构造分页构造器
        Page pageInfo = new Page(page,pageSize);

        //构造条件构造器
        LambdaQueryWrapper<Users> queryWrapper = new LambdaQueryWrapper();
        //添加过滤条件
        queryWrapper.eq(Users::getIsDeleted,0);
        queryWrapper.like(StringUtils.isNotEmpty(name), Users::getUsername,name);
        //添加排序条件
        queryWrapper.orderByDesc(Users::getModifyTime);

        //执行查询
        usersService.page(pageInfo,queryWrapper);

        return R.success(pageInfo);
    }
    /**
     * 根据id查询员工信息
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public R<Users> getById(@PathVariable Long id){
        Users emp = usersService.getById(id);
        return R.success(emp);

    }

    /**
     * 根据id修改员工信息
     * @param users
     * @return
     */
    @PutMapping
    public R<String> update(HttpServletRequest request,@RequestBody Users users){
        log.info(users.toString());

//        long id = Thread.currentThread().getId();
//        log.info("线程id为：{}",id);
//        Long empId = (Long)request.getSession().getAttribute("employee");
//        employee.setUpdateTime(LocalDateTime.now());
//        employee.setUpdateUser(empId);
        usersService.updateById(users);

        return R.success("员工信息修改成功!");
    }
}
