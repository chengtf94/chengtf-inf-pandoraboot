package com.example.ctf.pandora.api.service.deploy;

import com.example.ctf.pandora.api.common.exception.PandoraException;
import com.example.ctf.pandora.api.domain.Module;
import parse.Parsers;

import java.net.URL;

/**
 * @description: TODO
 * @author: 成腾飞
 * @date: 2025/8/31 00:54
 */
public interface ModuleFactory {

    Module createModule(URL url, Parsers parsers) throws PandoraException;

}
