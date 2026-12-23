package com.google.api;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface PublishingOrBuilder extends MessageLiteOrBuilder {
    String getApiShortName();

    ByteString getApiShortNameBytes();

    String getCodeownerGithubTeams(int i);

    ByteString getCodeownerGithubTeamsBytes(int i);

    int getCodeownerGithubTeamsCount();

    List<String> getCodeownerGithubTeamsList();

    String getDocTagPrefix();

    ByteString getDocTagPrefixBytes();

    String getDocumentationUri();

    ByteString getDocumentationUriBytes();

    String getGithubLabel();

    ByteString getGithubLabelBytes();

    ClientLibrarySettings getLibrarySettings(int i);

    int getLibrarySettingsCount();

    List<ClientLibrarySettings> getLibrarySettingsList();

    MethodSettings getMethodSettings(int i);

    int getMethodSettingsCount();

    List<MethodSettings> getMethodSettingsList();

    String getNewIssueUri();

    ByteString getNewIssueUriBytes();

    ClientLibraryOrganization getOrganization();

    int getOrganizationValue();

    String getProtoReferenceDocumentationUri();

    ByteString getProtoReferenceDocumentationUriBytes();

    String getRestReferenceDocumentationUri();

    ByteString getRestReferenceDocumentationUriBytes();
}
