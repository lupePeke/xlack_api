package com.xlack.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.stereotype.Service;

import com.xlack.service.UserMentionService;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;

@Data
@Slf4j
@Service
public class UserMentionServiceImpl implements UserMentionService {

    private static final Pattern PATTERN = Pattern.compile("@(\\w+)");

    @Override
    public List<String> extractMentions(String content) {
        log.debug("extractMentions: content='{}'", content);
        List<String> mentions = new ArrayList<>();
        Matcher matcher = PATTERN.matcher(content);

        while (matcher.find()) {
            mentions.add(matcher.group(1));
        }

        log.debug("extractMentions: found {} mentions", mentions.size());
        return mentions;
    }
}
